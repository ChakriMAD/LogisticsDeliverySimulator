package Model;

import java.time.LocalDate;

public class DeliveryRequest {

    private String requestId;
    private String sourceNodeId;
    private String destinationNodeId;
    private String product;
    private int quantity;
    private LocalDate deadline;

    private RequestStatus status = RequestStatus.PENDING;
    private double precomputedDistance;

    public DeliveryRequest(String requestId, String sourceNodeId, String destinationNodeId,
                           String product, int quantity, LocalDate deadline) {

        this.requestId = requestId;
        this.sourceNodeId = sourceNodeId;
        this.destinationNodeId = destinationNodeId;
        this.product = product;
        this.quantity = quantity;
        this.deadline = deadline;
    }

    public String getRequestId() { return requestId; }
    public String getSourceNodeId() { return sourceNodeId; }
    public String getDestinationNodeId() { return destinationNodeId; }
    public String getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public LocalDate getDeadline() { return deadline; }
    public RequestStatus getStatus() { return status; }
    public double getPrecomputedDistance() { return precomputedDistance; }

    public void setPrecomputedDistance(double dist) {
        this.precomputedDistance = dist;
    }



    public void setStatus(RequestStatus status) {
        this.status = status;
    }

    public void displayInfo() {
        System.out.println("=== Delivery Request ===");
        System.out.println("ID: " + requestId);
        System.out.println("From: " + sourceNodeId);
        System.out.println("To: " + destinationNodeId);
        System.out.println("Product: " + product);
        System.out.println("Qty: " + quantity);
        System.out.println("Deadline: " + deadline);
        System.out.println("Status: " + status);
    }
}
