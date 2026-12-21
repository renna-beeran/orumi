package io.github.rennabeeran.orumi.couple;

import io.github.rennabeeran.orumi.common.error.ApiException;
import org.springframework.http.HttpStatus;

public class NotInCoupleException extends ApiException {

    public NotInCoupleException(){
        super(HttpStatus.FORBIDDEN, "NOT_IN_COUPLE", "Create or join a couple before making a plan.");
    }
}
