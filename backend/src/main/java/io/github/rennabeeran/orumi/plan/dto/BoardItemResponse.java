package io.github.rennabeeran.orumi.plan.dto;

import io.github.rennabeeran.orumi.plan.ItemSize;
import io.github.rennabeeran.orumi.plan.ItemType;
import io.github.rennabeeran.orumi.plan.PlanItem;
import io.github.rennabeeran.orumi.plan.SharedMode;

import java.math.BigDecimal;

public record BoardItemResponse(Long id, Long ownerId, SharedMode sharedMode, ItemType type,
                                String title, BigDecimal target, String unit,
                                ItemSize size, boolean hidden) {

    public static BoardItemResponse from(PlanItem item, Long viewerId) {
        Long ownerId = item.getOwner() == null ? null : item.getOwner().getId();
        boolean hidden = !item.isVisibleToPartner() && !viewerId.equals(ownerId);

        if (hidden) {
            return new BoardItemResponse(item.getId(), ownerId, null, null,
                    null, null, null, item.getSize(), true);
        }
        return new BoardItemResponse(item.getId(), ownerId, item.getSharedMode(), item.getType(),
                item.getTitle(), item.getTarget(), item.getUnit(), item.getSize(), false);
    }
}
