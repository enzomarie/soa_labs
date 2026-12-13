package insa.soa.ecommerce.inventoryservice.service;

import insa.soa.ecommerce.inventoryservice.model.*;
import insa.soa.ecommerce.inventoryservice.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {

    private final ItemDatabase itemDatabase;

    public InventoryService(ItemDatabase itemDatabase) {
        this.itemDatabase = itemDatabase;
    }

    public List<Item> getAllItems() {
        return itemDatabase.findAll();
    }

    public Item addItem(Item item) {
        return itemDatabase.save(item);
    }

    public void updateItem(Integer id, Item updated) {
        Item item = itemDatabase.findById(id).orElseThrow(() -> new RuntimeException("Article introuvable : " + id));
        
        item.setName(updated.getName());
        item.setType(updated.getType());
        item.setQuantity(updated.getQuantity());
        itemDatabase.save(item);
    }

    public void deleteItem(Integer id) {
        itemDatabase.deleteById(id);
    }

    public boolean isAvailable(Integer itemId, int qty) {
    	boolean ret = itemDatabase.findById(itemId).map(item -> item.getQuantity() >= qty).orElse(false);
        return ret;
    }
}