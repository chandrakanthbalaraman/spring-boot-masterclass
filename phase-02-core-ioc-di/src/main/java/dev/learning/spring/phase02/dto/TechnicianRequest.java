package dev.learning.spring.phase02.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * TechnicianRequest
 */
public record TechnicianRequest(
   @NotBlank(message = "Name is required") String name
) {

}
