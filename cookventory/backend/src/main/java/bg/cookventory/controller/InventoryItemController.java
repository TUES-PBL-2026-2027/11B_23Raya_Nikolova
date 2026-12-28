
package bg.cookventory.controller;

import bg.cookventory.model.InventoryItem;
import bg.cookventory.service.InventoryItemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@CrossOrigin(origins = "http://localhost:5173")
public class InventoryItemController {

    private final InventoryItemService inventoryItemService;

    public InventoryItemController(InventoryItemService inventoryItemService) {
        this.inventoryItemService = inventoryItemService;
    }

    @GetMapping("/user/{userId}")
    public List<InventoryItem> getInventoryByUser(@PathVariable Long userId) {
        return inventoryItemService.getInventoryByUser(userId);
    }

    @PostMapping
    public InventoryItem addInventoryItem(@RequestBody InventoryItem item) {
        return inventoryItemService.addInventoryItem(item);
    }

    @PutMapping("/{id}")
    public InventoryItem updateInventoryItem(@PathVariable Long id, @RequestBody InventoryItem item) {
        return inventoryItemService.updateInventoryItem(id, item);
    }

    @DeleteMapping("/{id}")
    public void deleteInventoryItem(@PathVariable Long id) {
        inventoryItemService.deleteInventoryItem(id);
    }
}
