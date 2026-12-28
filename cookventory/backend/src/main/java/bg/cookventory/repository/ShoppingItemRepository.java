package bg.cookventory.repository;

import bg.cookventory.model.ShoppingItem;
import bg.cookventory.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShoppingItemRepository extends JpaRepository<ShoppingItem, Long> {

    List<ShoppingItem> findByUser(User user);
}