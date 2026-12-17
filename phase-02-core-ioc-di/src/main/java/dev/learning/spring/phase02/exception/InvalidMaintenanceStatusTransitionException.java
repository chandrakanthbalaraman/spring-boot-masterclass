package dev.learning.spring.phase02.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class InvalidMaintenanceStatusTransitionException extends RuntimeException {

	public InvalidMaintenanceStatusTransitionException(String message) {
		super(message);
	}
	public InvalidMaintenanceStatusTransitionException(String message, Throwable cause) {
		super(message, cause);
	}

}
