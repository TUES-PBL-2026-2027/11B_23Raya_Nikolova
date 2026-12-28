package bg.cookventory.repository;

import bg.cookventory.model.PlannedMeal;
import bg.cookventory.model.MealPlan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlannedMealRepository extends JpaRepository<PlannedMeal, Long> {

    List<PlannedMeal> findByMealPlan(MealPlan mealPlan);
}