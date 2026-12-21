package io.github.rennabeeran.orumi.plan.dto;

import io.github.rennabeeran.orumi.plan.ItemSize;
import io.github.rennabeeran.orumi.plan.ItemType;
import io.github.rennabeeran.orumi.plan.SharedMode;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record AddItemRequest(
        Long ownerId,                                   // empty = shared
        SharedMode sharedMode,                          // only for shared items
        @NotNull ItemType type,
        @NotBlank @Size(max = 150) String title,
        @NotNull @Positive @Digits(integer = 8, fraction = 2) BigDecimal target,
        @NotBlank @Size(max = 30) String unit,
        @NotNull ItemSize size,
        Boolean visibleToPartner) {
}
