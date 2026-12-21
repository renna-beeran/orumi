package io.github.rennabeeran.orumi.plan;

import io.github.rennabeeran.orumi.plan.dto.CreatePlanRequest;
import io.github.rennabeeran.orumi.plan.dto.PlanResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/plans")
public class PlanController {
    private final PlanService planService;

    public PlanController(PlanService planService){
        this.planService = planService;
    }

    @PostMapping
    public ResponseEntity<PlanResponse> create(
            @RequestHeader("X-User-Id") Long userId,
            @Valid @RequestBody CreatePlanRequest request ){

        Plan plan = planService.createPlan(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(PlanResponse.from(plan));
    }
}
