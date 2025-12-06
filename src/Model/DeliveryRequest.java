package Model;

import java.time.LocalDate;

public class DeliveryRequest {

    private String requestId;
    private String sourceNodeId;       // Warehouse or depot
    private String destinationNodeId;  // Customer location
    private String productName;
    private int quantity;
    private LocalDate deadline;

    private RequestStatus status;      // PENDING, ASSIGNED, DELIVERED, CANCELLED
    private double precomputedDistance; // used for sorting by distance

    // Constructor
    public DeliveryRequest(String requestId, String sourceNodeId, String destinationNodeId,
                           String productName, int quantity, LocalDate deadline) {

        this.requestId = requestId;
        this.sourceNodeId = sourceNodeId;
        this.destinationNodeId = destinationNodeId;
        this.productName = productName;
        this.quantity = quantity;
        this.deadline = deadline;

        this.status = RequestStatus.PENDING; // default initial state
    }

    // Getters
    public String getRequestId() {
        return requestId;
    }

    public String getSourceNodeId() {
        return sourceNodeId;
    }

    public String getDestinationNodeId() {
        return destinationNodeId;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public RequestStatus getStatus() {
        return status;
    }

    public double getPrecomputedDistance() {
        return precomputedDistance;
    }

    // Setters
    public void setPrecomputedDistance(double distance) {
        this.precomputedDistance = distance;
    }

    // Status control methods
    public void markAssigned() {
        this.status = RequestStatus.ASSIGNED;
    }

    public void markDelivered() {
        this.status = RequestStatus.DELIVERED;
    }

    public void markCancelled() {
        this.status = RequestStatus.CANCELLED;
    }

    // Display (optional but useful)
    public void displayInfo() {
        System.out.println("===== Delivery Request =====");
        System.out.println("ID : " + requestId);
        System.out.println("Pickup : " + sourceNodeId);
        System.out.println("Destination: " + destinationNodeId);
        System.out.println("Product  : " + productName);
        System.out.println("Quantity : " + quantity);
        System.out.println("Deadline : " + deadline);
        System.out.println("Status   : " + status);
        System.out.println("============================");
    }
}
