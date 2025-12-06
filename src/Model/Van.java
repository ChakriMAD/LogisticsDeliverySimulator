package Model;

public class Van extends Vehicle {

    // Vans consume less fuel than trucks (example rate)
    private static final double FUEL_RATE_PER_KM = 1.0;

    // Constructor
    public Van(String id, String startNodeId, int speed, int capacity) {
        super(id, VehicleType.VAN, startNodeId, speed, capacity);
    }

    // Polymorphic fuel calculation
    @Override
    public double calculateFuelConsumption(double distance) {
        return distance * FUEL_RATE_PER_KM;
    }

    // Display van info
    @Override
    public void displayInfo() {
        System.out.println("===== Van Information =====");
        System.out.println("ID : " + getId());
        System.out.println("Type : " + getType());
        System.out.println("Location : " + getCurrentNodeId());
        System.out.println("Speed : " + getSpeed());
        System.out.println("Capacity  : " + getCapacity());
        System.out.println("Completed : " + getDeliveriesCompleted());
        System.out.println("Status : " + getStatus());
        System.out.println("===========================");
    }
}
