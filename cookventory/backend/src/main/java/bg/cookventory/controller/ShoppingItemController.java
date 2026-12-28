
package bg.cookventory.controller;

import bg.cookventory.model.ShoppingItem;
import bg.cookventory.service.ShoppingItemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shopping-items")
@CrossOrigin(origins = "http://localhost:5173")
public class ShoppingItemController {

    private final ShoppingItemService shoppingItemService;

    public ShoppingItemController(ShoppingItemService shoppingItemService) {
        this.shoppingItemService = shoppingItemService;
    }

    @GetMapping("/user/{userId}")
    public List<ShoppingItem> getShoppingItemsByUser(@PathVariable Long userId) {
        return shoppingItemService.getShoppingListByUser(userId);
    }

    @PostMapping
    public ShoppingItem addShoppingItem(@RequestBody ShoppingItem shoppingItem) {
        return shoppingItemService.addShoppingItem(shoppingItem);
    }

    @PutMapping("/{id}")
    public ShoppingItem updateShoppingItem(@PathVariable Long id, @RequestBody ShoppingItem shoppingItem) {
        return shoppingItemService.updateShoppingItem(id, shoppingItem);
    }

    @DeleteMapping("/{id}")
    public void deleteShoppingItem(@PathVariable Long id) {
        shoppingItemService.deleteShoppingItem(id);
    }
}
