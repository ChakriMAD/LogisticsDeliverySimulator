package Model;

import java.util.HashMap;
import java.util.Map;

public class Warehouse extends Location {

    private Map<String, Integer> inventory;

    // Constructor (Warehouse always has type WAREHOUSE)
    public Warehouse(String id, String name) {
        super(id, name, LocationType.WAREHOUSE);
        this.inventory = new HashMap<>();
    }

    // Add items to inventory
    public void addItem(String product, int qty) {
        inventory.put(product, inventory.getOrDefault(product, 0) + qty);
    }

    // Remove items (used when fulfilling requests)
    public void removeItem(String product, int qty) {
        int currentStock = inventory.getOrDefault(product, 0);
        inventory.put(product, Math.max(0, currentStock - qty));
    }

    // Get quantity in stock
    public int getStock(String product) {
        return inventory.getOrDefault(product, 0);
    }

    // Polymorphic display method
    @Override
    public void displayInfo() {
        System.out.println("===== Warehouse Information =====");
        System.out.println("ID : " + getId());
        System.out.println("Name : " + getName());
        System.out.println("Type : " + getType());
        System.out.println("Inventory: " + inventory);
        System.out.println("=================================");
    }
}
