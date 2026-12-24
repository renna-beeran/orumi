package io.github.rennabeeran.orumi.plan;

import io.github.rennabeeran.orumi.auth.User;
import io.github.rennabeeran.orumi.common.error.BadRequestException;
import io.github.rennabeeran.orumi.couple.Couple;
import io.github.rennabeeran.orumi.couple.CoupleService;
import io.github.rennabeeran.orumi.plan.dto.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;

@Service
public class PlanService {

    private final PlanRepository planRepository;
    private final PlanItemRepository planItemRepository;
    private final CoupleService coupleService;
    private final Clock clock;

    public PlanService(PlanRepository planRepository, PlanItemRepository planItemRepository,
                       CoupleService coupleService, Clock clock){
        this.planRepository = planRepository;
        this.planItemRepository = planItemRepository;
        this.coupleService = coupleService;
        this.clock = clock;
    }

    @Transactional
    public Plan createPlan(Long userId, CreatePlanRequest request){
        Couple couple = coupleService.getCoupleOf(userId);
        LocalDate endsOn = calculateEnd(request.period(), request.startsOn(), couple.getWeekStartsOn());

        if(planRepository.existsByCoupleIdAndPeriodAndEndsOn(couple.getId(), request.period(), endsOn)){
            throw new PlanAlreadyExistsException(request.period());
        }

        return planRepository.save(new Plan(couple, request.period(), request.startsOn(), endsOn));
    }

    private LocalDate calculateEnd(PlanPeriod period, LocalDate startsOn, DayOfWeek weekStartsOn){
        return switch(period){
            case WEEKLY -> startsOn.with(TemporalAdjusters.nextOrSame(weekStartsOn.minus(1)));
            case MONTHLY -> startsOn.with(TemporalAdjusters.lastDayOfMonth());
            case YEARLY -> startsOn.with(TemporalAdjusters.lastDayOfYear());
        };
    }

    @Transactional
    public PlanItem addItem(Long userId, Long planId, AddItemRequest request){
        Couple couple = coupleService.getCoupleOf(userId);

        Plan plan = planRepository.findByIdAndCoupleId(planId, couple.getId())
                .orElseThrow(PlanNotFoundException::new);

        if (plan.getClosedAt() != null) {
            throw new PlanClosedException();
        }

        boolean hasOwner = request.ownerId() != null;
        boolean hasMode = request.sharedMode() != null;
        if (hasOwner == hasMode) {                                           // exactly one
            throw new BadRequestException("OWNER_OR_SHARED",
                    "Choose an owner, or make it shared with ANY or EACH.");
        }

        User owner = hasOwner ? coupleService.getMember(couple, request.ownerId()) : null;

        boolean visible = request.visibleToPartner() == null || request.visibleToPartner();
        if (!visible && (owner == null || !owner.getId().equals(userId))) {
            throw new BadRequestException("PRIVATE_NOT_ALLOWED",
                    "Only the owner can make an item private.");
        }

        return planItemRepository.save(new PlanItem(plan, owner, request.sharedMode(),
                request.type(), request.title(), request.target(), request.unit(),
                request.size(), visible));

    }

    @Transactional(readOnly = true)
    public PlanBoardResponse getCurrentBoard(Long userId, PlanPeriod period) {
        Couple couple = coupleService.getCoupleOf(userId);
        LocalDate today = LocalDate.now(clock);
        LocalDate endsOn = calculateEnd(period, today, couple.getWeekStartsOn());

        Plan plan = planRepository.findByCoupleIdAndPeriodAndEndsOn(couple.getId(), period, endsOn)
                .orElseThrow(PlanNotFoundException::new);

        List<BoardItemResponse> items = planItemRepository.findByPlanIdOrderByIdAsc(plan.getId())
                .stream()
                .map(item -> BoardItemResponse.from(item, userId))
                .toList();

        return new PlanBoardResponse(PlanResponse.from(plan), items);
    }
}
