package io.github.rennabeeran.orumi.plan.dto;

import java.util.List;

public record PlanBoardResponse(PlanResponse plan, List<BoardItemResponse> items) {
}
