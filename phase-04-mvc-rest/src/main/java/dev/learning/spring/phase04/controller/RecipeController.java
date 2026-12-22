package dev.learning.spring.phase04.controller;

@RestController
@RequestMapping("/api/v1/recipes")
public class RecipeController {
   private final RecipeService recipeService;

   public RecipeController(RecipeService recipeService) {
    this.recipeService = recipeService;
   }

}
