package bg.cookventory.repository;

import bg.cookventory.model.InventoryItem;
import bg.cookventory.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InventoryItemRepository extends JpaRepository<InventoryItem, Long> {

    List<InventoryItem> findByUser(User user);
}