package insa.soa.ecommerce.inventoryservice.controller;

import insa.soa.ecommerce.inventoryservice.model.Item;
import insa.soa.ecommerce.inventoryservice.service.InventoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/items")
    public List<Item> getAllItems() {
        return inventoryService.getAllItems();
    }

    @PostMapping("/items")
    public Item addItem(@RequestBody Item item) {
        return inventoryService.addItem(item);
    }

    @PutMapping("/items/{id}")
    public String updateItem(@PathVariable Integer id, @RequestBody Item item) {
        inventoryService.updateItem(id, item);
        return "Article mis à jour";
    }

    @DeleteMapping("/items/{id}")
    public String deleteItem(@PathVariable Integer id) {
        inventoryService.deleteItem(id);
        return "Article supprimé";
    }

    @GetMapping("/check")
    public boolean checkStock(@RequestParam Integer itemId, @RequestParam int qty) {
        return inventoryService.isAvailable(itemId, qty);
    }
}