package dev.learning.spring.phase04.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;

public record CreateRecipe(
    @NotBlank(message = "Name is required")
    String name,
    @NotBlank(message = "Description is required")
    String description,
    @NotBlank(message = "Category is required")
    String category,
    @NotBlank(message = "Cooking time is required")
    String cookingTime,
    @NotBlank(message = "Ingredients are required")
    List<Ingredients> ingredients,
    @NotBlank(message = "Instructions are required")
    String instructions,
    @NotBlank(message = "Image is required")
    String image,
    String video,
    String tags
) {

}
