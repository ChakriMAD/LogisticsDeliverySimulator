package Model;

import CustomExceptions.InsufficientInventoryException;
import java.util.HashMap;

public class Warehouse extends Location {

    private HashMap<String, Integer> inventory = new HashMap<>();

    public Warehouse(String id, String name) {
        super(id, name, LocationType.WAREHOUSE);
    }

    public void addItem(String product, int qty) {
        int current = inventory.getOrDefault(product, 0);
        inventory.put(product, current + qty);
    }

    public void removeItem(String product, int qty) throws InsufficientInventoryException {
        int current = inventory.getOrDefault(product, 0);

        if (qty > current) {
            throw new InsufficientInventoryException("Not enough stock of " + product);
        }

        inventory.put(product, current - qty);
    }

    public int getStock(String product) {
        return inventory.getOrDefault(product, 0);
    }

    @Override
    public void displayInfo() {
        System.out.println("=== Warehouse ===");
        System.out.println("ID   : " + getId());
        System.out.println("Name : " + getName());
        System.out.println("Inventory: " + inventory);
    }
}
