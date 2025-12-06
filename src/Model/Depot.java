package Model;

public class Depot extends Location {

    // Constructor
    public Depot(String id, String name) {
        super(id, name, LocationType.DEPOT);
    }

    // Polymorphic display method
    @Override
    public void displayInfo() {
        System.out.println("===== Depot Information =====");
        System.out.println("ID  : " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Type : " + getType());
        System.out.println("=============================");
    }
}
