package Model;

public abstract class Vehicle {

    private String id;
    private VehicleType type;
    private String currentNodeId;
    private int capacity;
    private int speed;
    private int deliveriesCompleted;

    private VehicleStatus status;
    private DeliveryRequest currentRequest;

    // Constructor
    public Vehicle(String id, VehicleType type, String currentNodeId, int speed, int capacity) {
        this.id = id;
        this.type = type;
        this.currentNodeId = currentNodeId;
        this.speed = speed;
        this.capacity = capacity;
        this.deliveriesCompleted = 0;
        this.status = VehicleStatus.IDLE;
        this.currentRequest = null;
    }

    // Abstract polymorphic methods
    public abstract double calculateFuelConsumption(double distance);

    public abstract void displayInfo();

    // Assign a request to this vehicle
    public void assignRequest(DeliveryRequest req) {
        this.currentRequest = req;
        this.status = VehicleStatus.MOVING;
        req.markAssigned();
    }

    // When vehicle completes a delivery
    public void completeDelivery() {
        if (currentRequest != null) {
            currentRequest.markDelivered();
            deliveriesCompleted++;
            currentRequest = null;
            status = VehicleStatus.IDLE;
        }
    }

    // Getters
    public String getId() {
        return id;
    }

    public VehicleType getType() {
        return type;
    }

    public String getCurrentNodeId() {
        return currentNodeId;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getSpeed() {
        return speed;
    }

    public int getDeliveriesCompleted() {
        return deliveriesCompleted;
    }

    public VehicleStatus getStatus() {
        return status;
    }
    public void setStatus(VehicleStatus status) {
        this.status = status;
    }


    public DeliveryRequest getCurrentRequest() {
        return currentRequest;
    }

// Setters
}