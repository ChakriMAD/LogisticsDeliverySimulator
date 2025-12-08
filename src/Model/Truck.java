package Model;

public class Truck extends Vehicle {

    private static final double FUEL_RATE_PER_KM = 1.8;

    public Truck(String id, String startNodeId, int speed, int capacity) {
        super(id, VehicleType.TRUCK, startNodeId, speed, capacity);
    }

    @Override
    public double calculateFuelConsumption(double distance) {
        return distance * FUEL_RATE_PER_KM;
    }

    @Override
    public void displayInfo() {
        System.out.println("===== Truck =====");
        System.out.println("ID: " + getId());
        System.out.println("Node: " + getCurrentNodeId());
        System.out.println("Speed: " + getSpeed());
        System.out.println("Capacity: " + getCapacity());
        System.out.println("Deliveries: " + getDeliveriesCompleted());
        System.out.println("Status: " + getStatus());
        System.out.println("=================");
    }
}
