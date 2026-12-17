package dev.learning.spring.phase02.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * TechnicianNotFoundException
 */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class TechnicianNotFoundException extends RuntimeException {

    public TechnicianNotFoundException(String message) {
        super(message);
    }
    public TechnicianNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
