package Model;

import java.util.List;

public abstract class Vehicle {

    private String id;
    private VehicleType type;
//Position and movement on the MAP
    private String currentNodeId;
    private String targetNodeId;
    private List<String> path;
    private int pathIndex;

    private double remainingDistance;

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
        this.path = null;
        this.pathIndex = 0;
        this.remainingDistance = 0;
        this.targetNodeId = null;
    }


    // Polymorphic abstract methods

    public abstract double calculateFuelConsumption(double distance);
    public abstract void displayInfo();


    // Request assignment

    public void assignRequest(DeliveryRequest req) {
        this.currentRequest = req;
        this.status = VehicleStatus.MOVING;
        req.markAssigned();
    }

    // Complete Delivery (which means reached  final destination node )
    public void completeDelivery() {
        if (currentRequest != null) {
            currentRequest.markDelivered();
            deliveriesCompleted++;

            //  After delivery the vehicle becomes idle
            currentRequest = null;
            path = null;
            pathIndex = 0;
            remainingDistance = 0;
            targetNodeId = null;
            status = VehicleStatus.IDLE;
        }
    }


    // setters

    public void setPath(List<String> path) {
        this.path = path;
        this.pathIndex = 0;
    }

    public List<String> getPath() {
        return path;
    }

    public void setRemainingDistance(double d) {
        this.remainingDistance = d;
    }

    public double getRemainingDistance() {
        return remainingDistance;
    }

    public void advancePathIndex() {
        pathIndex++;
    }

    public int getPathIndex() {
        return pathIndex;
    }

    public void setTargetNodeId(String id) {
        this.targetNodeId = id;
    }

    public String getTargetNodeId() {
        return targetNodeId;
    }

    public void updateCurrentNode(String nodeId) {
        this.currentNodeId = nodeId;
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
}
