package io.github.rennabeeran.orumi.plan;

import io.github.rennabeeran.orumi.common.error.ApiException;
import org.springframework.http.HttpStatus;

public class PlanClosedException extends ApiException {
    public PlanClosedException(){
        super(HttpStatus.CONFLICT, "PLAN_CLOSED", "This plan is closed. Add items to the current plan.");
    }
}
