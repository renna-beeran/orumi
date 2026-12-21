package io.github.rennabeeran.orumi.plan.dto;

import io.github.rennabeeran.orumi.plan.Plan;
import io.github.rennabeeran.orumi.plan.PlanPeriod;

import java.time.LocalDate;

public record PlanResponse(Long id, PlanPeriod period, LocalDate startsOn, LocalDate endsOn) {

    public static PlanResponse from(Plan plan){
        return new PlanResponse(plan.getId(), plan.getPeriod(), plan.getStartsOn(), plan.getEndsOn());
    }
}
