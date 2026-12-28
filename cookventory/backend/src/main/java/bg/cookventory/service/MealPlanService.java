
package bg.cookventory.service;

import bg.cookventory.model.MealPlan;
import bg.cookventory.model.User;
import bg.cookventory.repository.MealPlanRepository;
import bg.cookventory.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MealPlanService {

    private final MealPlanRepository mealPlanRepository;
    private final UserRepository userRepository;

    public MealPlanService(MealPlanRepository mealPlanRepository, UserRepository userRepository) {
        this.mealPlanRepository = mealPlanRepository;
        this.userRepository = userRepository;
    }

    public List<MealPlan> getMealPlansByUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return mealPlanRepository.findByUser(user);
    }

    public MealPlan createMealPlan(MealPlan mealPlan) {
        return mealPlanRepository.save(mealPlan);
    }

    public MealPlan updateMealPlan(Long id, MealPlan updatedMealPlan) {
        MealPlan mealPlan = mealPlanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Meal plan not found"));

        mealPlan.setStartDate(updatedMealPlan.getStartDate());
        mealPlan.setEndDate(updatedMealPlan.getEndDate());

        return mealPlanRepository.save(mealPlan);
    }

    public void deleteMealPlan(Long id) {
        MealPlan mealPlan = mealPlanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Meal plan not found"));

        mealPlanRepository.delete(mealPlan);
    }
}
