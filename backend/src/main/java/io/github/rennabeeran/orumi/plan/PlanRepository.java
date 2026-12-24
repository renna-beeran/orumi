package io.github.rennabeeran.orumi.plan;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface PlanRepository extends JpaRepository<Plan, Long> {

    boolean existsByCoupleIdAndPeriodAndEndsOn(Long coupleId, PlanPeriod period, LocalDate endsOn);
    Optional<Plan> findByIdAndCoupleId(Long id, Long coupleId);
    Optional<Plan> findByCoupleIdAndPeriodAndEndsOn(Long coupleId, PlanPeriod period, LocalDate endsOn);
}
