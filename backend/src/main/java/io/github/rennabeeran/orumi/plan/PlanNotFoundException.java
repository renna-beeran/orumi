package io.github.rennabeeran.orumi.plan;

import io.github.rennabeeran.orumi.common.error.ApiException;
import org.springframework.http.HttpStatus;

public class PlanNotFoundException extends ApiException {

    public PlanNotFoundException(){
        super(HttpStatus.NOT_FOUND, "PLAN_NOT_FOUND", "Plan not found.");
    }
}
