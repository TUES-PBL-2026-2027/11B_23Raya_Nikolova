package bg.cookventory.repository;

import bg.cookventory.model.MealPlan;
import bg.cookventory.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MealPlanRepository extends JpaRepository<MealPlan, Long> {

    List<MealPlan> findByUser(User user);
}