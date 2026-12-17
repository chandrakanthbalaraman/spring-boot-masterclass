package dev.learning.spring.phase02.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class MaintenanceNotFoundException extends RuntimeException {

	public MaintenanceNotFoundException(String message) {
		super(message);
	}

	public MaintenanceNotFoundException(String message, Throwable cause) {
		super(message, cause);
	}

}
