package io.github.rennabeeran.orumi.plan;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface PlanRepository extends JpaRepository<Plan, Long> {

    boolean existsByCoupleIdAndPeriodAndEndsOn(Long coupleId, PlanPeriod period, LocalDate endsOn);
}
