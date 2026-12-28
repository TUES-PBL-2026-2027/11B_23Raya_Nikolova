
package bg.cookventory.service;

import bg.cookventory.model.Ingredient;
import bg.cookventory.repository.IngredientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IngredientService {

    private final IngredientRepository ingredientRepository;

    public IngredientService(IngredientRepository ingredientRepository) {
        this.ingredientRepository = ingredientRepository;
    }

    public List<Ingredient> getAllIngredients() {
        return ingredientRepository.findAll();
    }

    public Ingredient getIngredientById(Long id) {
        return ingredientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ingredient not found"));
    }

    public Ingredient createIngredient(Ingredient ingredient) {
        return ingredientRepository.save(ingredient);
    }

    public Ingredient updateIngredient(Long id, Ingredient updatedIngredient) {
        Ingredient ingredient = getIngredientById(id);

        ingredient.setName(updatedIngredient.getName());
        ingredient.setCalories(updatedIngredient.getCalories());
        ingredient.setProtein(updatedIngredient.getProtein());
        ingredient.setCarbs(updatedIngredient.getCarbs());
        ingredient.setFat(updatedIngredient.getFat());

        return ingredientRepository.save(ingredient);
    }

    public void deleteIngredient(Long id) {
        Ingredient ingredient = getIngredientById(id);
        ingredientRepository.delete(ingredient);
    }

    public List<Ingredient> searchIngredients(String name) {
        return ingredientRepository.findByNameContainingIgnoreCase(name);
    }
}
