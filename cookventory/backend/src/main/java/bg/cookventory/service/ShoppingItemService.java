
package bg.cookventory.service;

import bg.cookventory.model.ShoppingItem;
import bg.cookventory.model.User;
import bg.cookventory.repository.ShoppingItemRepository;
import bg.cookventory.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShoppingItemService {

    private final ShoppingItemRepository shoppingItemRepository;
    private final UserRepository userRepository;

    public ShoppingItemService(
            ShoppingItemRepository shoppingItemRepository,
            UserRepository userRepository) {
        this.shoppingItemRepository = shoppingItemRepository;
        this.userRepository = userRepository;
    }

    public List<ShoppingItem> getShoppingListByUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return shoppingItemRepository.findByUser(user);
    }

    public ShoppingItem addShoppingItem(ShoppingItem item) {
        return shoppingItemRepository.save(item);
    }

    public ShoppingItem updateShoppingItem(Long id, ShoppingItem updatedItem) {
        ShoppingItem item = shoppingItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Shopping item not found"));

        item.setIngredient(updatedItem.getIngredient());
        item.setQuantity(updatedItem.getQuantity());
        item.setPurchased(updatedItem.isPurchased());

        return shoppingItemRepository.save(item);
    }

    public void deleteShoppingItem(Long id) {
        ShoppingItem item = shoppingItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Shopping item not found"));

        shoppingItemRepository.delete(item);
    }
}
