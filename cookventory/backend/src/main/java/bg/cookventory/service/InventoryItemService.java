
package bg.cookventory.service;

import bg.cookventory.model.InventoryItem;
import bg.cookventory.model.User;
import bg.cookventory.repository.InventoryItemRepository;
import bg.cookventory.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryItemService {

    private final InventoryItemRepository inventoryItemRepository;
    private final UserRepository userRepository;

    public InventoryItemService(
            InventoryItemRepository inventoryItemRepository,
            UserRepository userRepository) {
        this.inventoryItemRepository = inventoryItemRepository;
        this.userRepository = userRepository;
    }

    public List<InventoryItem> getInventoryByUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return inventoryItemRepository.findByUser(user);
    }

    public InventoryItem addInventoryItem(InventoryItem item) {
        return inventoryItemRepository.save(item);
    }

    public InventoryItem updateInventoryItem(Long id, InventoryItem updatedItem) {
        InventoryItem item = inventoryItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inventory item not found"));

        item.setIngredient(updatedItem.getIngredient());
        item.setQuantity(updatedItem.getQuantity());
        item.setExpiryDate(updatedItem.getExpiryDate());

        return inventoryItemRepository.save(item);
    }

    public void deleteInventoryItem(Long id) {
        InventoryItem item = inventoryItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inventory item not found"));

        inventoryItemRepository.delete(item);
    }
}
