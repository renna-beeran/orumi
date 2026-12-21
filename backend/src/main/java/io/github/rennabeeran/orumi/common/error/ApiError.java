package io.github.rennabeeran.orumi.common.error;

import org.springframework.http.HttpStatus;

import java.time.Instant;

public record ApiError(int status, String code, String message, Instant timestamp) {

    public static ApiError of(HttpStatus status, String code, String message){
        return new ApiError(status.value(), code, message, Instant.now());
    }
}
