package io.github.rennabeeran.orumi.plan.dto;

import io.github.rennabeeran.orumi.plan.ItemSize;
import io.github.rennabeeran.orumi.plan.ItemType;
import io.github.rennabeeran.orumi.plan.PlanItem;
import io.github.rennabeeran.orumi.plan.SharedMode;

import java.math.BigDecimal;

public record PlanItemResponse(Long id, Long ownerId, SharedMode sharedMode, ItemType type,
                               String title, BigDecimal target, String unit,
                               ItemSize size, boolean visibleToPartner) {

    public static PlanItemResponse from(PlanItem item){
        Long ownerId = item.getOwner() == null ? null : item.getOwner().getId();
        return new PlanItemResponse(item.getId(), ownerId, item.getSharedMode(),
                item.getType(), item.getTitle(), item.getTarget(), item.getUnit(),
                item.getSize(), item.isVisibleToPartner());
    }
}
