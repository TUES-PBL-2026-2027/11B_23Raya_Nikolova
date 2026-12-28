
package bg.cookventory.controller;

import bg.cookventory.model.PlannedMeal;
import bg.cookventory.service.PlannedMealService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/planned-meals")
@CrossOrigin(origins = "http://localhost:5173")
public class PlannedMealController {

    private final PlannedMealService plannedMealService;

    public PlannedMealController(PlannedMealService plannedMealService) {
        this.plannedMealService = plannedMealService;
    }

    @GetMapping("/meal-plan/{mealPlanId}")
    public List<PlannedMeal> getPlannedMealsByMealPlan(@PathVariable Long mealPlanId) {
        return plannedMealService.getPlannedMealsByMealPlan(mealPlanId);
    }

    @PostMapping
    public PlannedMeal addPlannedMeal(@RequestBody PlannedMeal plannedMeal) {
        return plannedMealService.addPlannedMeal(plannedMeal);
    }

    @DeleteMapping("/{id}")
    public void deletePlannedMeal(@PathVariable Long id) {
        plannedMealService.deletePlannedMeal(id);
    }
}
