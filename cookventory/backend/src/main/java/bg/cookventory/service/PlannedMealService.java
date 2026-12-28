
package bg.cookventory.service;

import bg.cookventory.model.PlannedMeal;
import bg.cookventory.model.MealPlan;
import bg.cookventory.repository.PlannedMealRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlannedMealService {

    private final PlannedMealRepository plannedMealRepository;

    public PlannedMealService(PlannedMealRepository plannedMealRepository) {
        this.plannedMealRepository = plannedMealRepository;
    }

    public List<PlannedMeal> getMealsByPlan(MealPlan mealPlan) {
        return plannedMealRepository.findByMealPlan(mealPlan);
    }

    public PlannedMeal addPlannedMeal(PlannedMeal plannedMeal) {
        return plannedMealRepository.save(plannedMeal);
    }

    public void deletePlannedMeal(Long id) {
        PlannedMeal plannedMeal = plannedMealRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Planned meal not found"));

        plannedMealRepository.delete(plannedMeal);
    }
}
