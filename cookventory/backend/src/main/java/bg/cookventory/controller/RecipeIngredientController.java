
package bg.cookventory.controller;

import bg.cookventory.model.RecipeIngredient;
import bg.cookventory.service.RecipeIngredientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recipe-ingredients")
@CrossOrigin(origins = "http://localhost:5173")
public class RecipeIngredientController {

    private final RecipeIngredientService recipeIngredientService;

    public RecipeIngredientController(RecipeIngredientService recipeIngredientService) {
        this.recipeIngredientService = recipeIngredientService;
    }

    @GetMapping("/recipe/{recipeId}")
    public List<RecipeIngredient> getIngredientsByRecipe(@PathVariable Long recipeId) {
        return recipeIngredientService.getIngredientsByRecipe(recipeId);
    }

    @PostMapping
    public RecipeIngredient addRecipeIngredient(@RequestBody RecipeIngredient recipeIngredient) {
        return recipeIngredientService.addRecipeIngredient(recipeIngredient);
    }

    @DeleteMapping("/{id}")
    public void deleteRecipeIngredient(@PathVariable Long id) {
        recipeIngredientService.deleteRecipeIngredient(id);
    }
}
