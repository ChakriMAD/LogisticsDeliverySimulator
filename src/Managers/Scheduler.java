package Managers;

import Model.DeliveryRequest;
import Model.RequestStatus;
import Model.Vehicle;
import Model.VehicleStatus;

import java.util.*;

public class Scheduler {

    private Queue<DeliveryRequest> requestQueue;
    private Map<String, DeliveryRequest> allRequests;

    public Scheduler() {
        requestQueue = new LinkedList<>();
        allRequests = new HashMap<>();
    }

    // Add a request to the system (FIFO)
    public void addRequest(DeliveryRequest request) {
        requestQueue.add(request);
        allRequests.put(request.getRequestId(), request);
    }

    // Assign next request to an available vehicle
    public DeliveryRequest assignNextRequest(Vehicle vehicle) {
        if (vehicle == null || vehicle.getStatus() != VehicleStatus.IDLE) {
            return null;
        }

        DeliveryRequest next = requestQueue.poll();
        if (next != null) {
            vehicle.assignRequest(next);
        }

        return next; // return the assigned request
    }

    // Cancel a request by ID
    public boolean cancelRequest(String requestId) {
        DeliveryRequest req = allRequests.get(requestId);
        if (req == null) return false;

        // Remove from queue
        requestQueue.remove(req);

        // Mark as cancelled
        req.markCancelled();

        return true;
    }

    // Override: force a specific request to be assigned to a specific vehicle
    public boolean overrideRequest(Vehicle vehicle, String requestId) {
        DeliveryRequest req = allRequests.get(requestId);

        if (vehicle == null || req == null) return false;
        if (vehicle.getStatus() != VehicleStatus.IDLE) return false;

        // Remove from queue if it's still pending
        requestQueue.remove(req);

        // Assign directly
        vehicle.assignRequest(req);

        return true;
    }

    // Get all pending requests (for display or sorting)
    public List<DeliveryRequest> getPendingRequests() {
        return new ArrayList<>(requestQueue);
    }

    // Check if queue is empty
    public boolean isEmpty() {
        return requestQueue.isEmpty();
    }
}
