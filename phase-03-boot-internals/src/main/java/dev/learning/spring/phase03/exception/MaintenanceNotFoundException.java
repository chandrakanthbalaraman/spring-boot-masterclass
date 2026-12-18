package dev.learning.spring.phase03.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * MaintenanceNotFoundException
 */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class MaintenanceNotFoundException extends RuntimeException {
    public MaintenanceNotFoundException(String message) {
        super(message);
    }

    public MaintenanceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

}
