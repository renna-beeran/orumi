package io.github.rennabeeran.orumi.plan.dto;

import io.github.rennabeeran.orumi.plan.PlanPeriod;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CreatePlanRequest(
        @NotNull PlanPeriod period,
        @NotNull LocalDate startsOn
        ) {}
