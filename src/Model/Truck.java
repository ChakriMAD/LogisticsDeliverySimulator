package Model;

public class Truck extends Vehicle {

    // You can adjust the fuel rate if needed for simulation
    private static final double FUEL_RATE_PER_KM = 1.8;

    // Constructor
    public Truck(String id, String startNodeId, int speed, int capacity) {
        super(id, VehicleType.TRUCK, startNodeId, speed, capacity);
    }

    // Fuel consumption formula (polymorphism)
    @Override
    public double calculateFuelConsumption(double distance) {
        return distance * FUEL_RATE_PER_KM;
    }

    // Display truck info
    @Override
    public void displayInfo() {
        System.out.println("===== Truck Information =====");
        System.out.println("ID : " + getId());
        System.out.println("Type  : " + getType());
        System.out.println("Location  : " + getCurrentNodeId());
        System.out.println("Speed : " + getSpeed());
        System.out.println("Capacity: " + getCapacity());
        System.out.println("Completed  : " + getDeliveriesCompleted());
        System.out.println("Status  : " + getStatus());
        System.out.println("=============================");
    }
}
