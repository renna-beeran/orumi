package io.github.rennabeeran.orumi.plan;

import io.github.rennabeeran.orumi.couple.Couple;
import io.github.rennabeeran.orumi.couple.CoupleService;
import io.github.rennabeeran.orumi.plan.dto.CreatePlanRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;

@Service
public class PlanService {

    private final PlanRepository planRepository;
    private final CoupleService coupleService;

    public PlanService(PlanRepository planRepository, CoupleService coupleService){
        this.planRepository = planRepository;
        this.coupleService = coupleService;
    }

    @Transactional
    public Plan createPlan(Long userId, CreatePlanRequest request){
        Couple couple = coupleService.getCoupleOf(userId);
        LocalDate endsOn = calculateEnd(request.period(), request.startsOn(), couple.getWeekStartsOn());

        if(planRepository.existsByCoupleIdAndPeriodAndEndsOn(couple.getId(), request.period(), endsOn)){
            throw new IllegalStateException("This plan already exists");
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

}
