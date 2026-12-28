
package bg.cookventory.service;

import bg.cookventory.model.RecipeIngredient;
import bg.cookventory.model.Recipe;
import bg.cookventory.repository.RecipeIngredientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeIngredientService {

    private final RecipeIngredientRepository recipeIngredientRepository;

    public RecipeIngredientService(RecipeIngredientRepository recipeIngredientRepository) {
        this.recipeIngredientRepository = recipeIngredientRepository;
    }

    public List<RecipeIngredient> getIngredientsByRecipe(Recipe recipe) {
        return recipeIngredientRepository.findByRecipe(recipe);
    }

    public RecipeIngredient addRecipeIngredient(RecipeIngredient recipeIngredient) {
        return recipeIngredientRepository.save(recipeIngredient);
    }

    public void deleteRecipeIngredient(Long id) {
        RecipeIngredient recipeIngredient = recipeIngredientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recipe ingredient not found"));

        recipeIngredientRepository.delete(recipeIngredient);
    }
}
