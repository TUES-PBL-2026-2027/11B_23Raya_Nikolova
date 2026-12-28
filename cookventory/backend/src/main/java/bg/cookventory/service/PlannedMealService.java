
package bg.cookventory.service;

import bg.cookventory.model.PlannedMeal;
import bg.cookventory.model.MealPlan;
import bg.cookventory.repository.PlannedMealRepository;
import bg.cookventory.repository.MealPlanRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlannedMealService {

    private final PlannedMealRepository plannedMealRepository;
    private final MealPlanRepository mealPlanRepository;

    public PlannedMealService(
            PlannedMealRepository plannedMealRepository,
            MealPlanRepository mealPlanRepository) {
        this.plannedMealRepository = plannedMealRepository;
        this.mealPlanRepository = mealPlanRepository;
    }

    public List<PlannedMeal> getPlannedMealsByMealPlan(Long mealPlanId) {
        MealPlan mealPlan = mealPlanRepository.findById(mealPlanId)
                .orElseThrow(() -> new RuntimeException("Meal plan not found"));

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
