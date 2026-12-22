package dev.learning.spring.phase04.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Ingredients
 */
public record Ingredients(
    @NotBlank(message = "Name is required")
    String name,
    @NotBlank(message = "Quantity is required")
    String quantity,
    @NotBlank(message = "Unit is required")
    String unit
) {

}
