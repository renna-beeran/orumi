package io.github.rennabeeran.orumi.plan;

import io.github.rennabeeran.orumi.common.error.ApiException;
import org.springframework.http.HttpStatus;

import java.util.Locale;

public class PlanAlreadyExistsException extends ApiException {

    public PlanAlreadyExistsException(PlanPeriod period){
        super(HttpStatus.CONFLICT, "PLAN_ALREADY_EXISTS", "A " + period.name().toLowerCase() + " plan already exists for these dates.");
    }
}
