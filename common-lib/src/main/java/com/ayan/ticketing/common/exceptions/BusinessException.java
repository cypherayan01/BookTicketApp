package com.ayan.ticketing.common.exceptions;

import lombok.Getter;
import org.springframework.http.HttpStatus;

/**
 * Base for all business exceptions in the system.
 * Carries an HTTP status so the global exception handler can map it cleanly.
 */
@Getter
public class BusinessException extends RuntimeException {

    private final HttpStatus status;

    public BusinessException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }

    public BusinessException(String message) {
        this(message, HttpStatus.BAD_REQUEST);
    }
}
