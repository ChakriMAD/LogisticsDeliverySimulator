package Managers;

import CustomExceptions.InsufficientInventoryException;
import Model.*;
import java.util.*;
import java.util.HashMap;


public class Scheduler {

    private final Queue<DeliveryRequest> requestQueue;     // FIFO queue
    private final HashMap<String, DeliveryRequest> allRequests; // All requests ever seen

    public Scheduler() {
        requestQueue = new LinkedList<>();
        allRequests = new HashMap<>();
    }


    // ADD A REQUEST (FROM TxtReader)

    public void addRequest(DeliveryRequest request) {
        requestQueue.add(request);
        allRequests.put(request.getRequestId(), request);
        request.setStatus(RequestStatus.PENDING);
    }


    // ASSIGN NEXT REQUEST TO VEHICLE (FIFO)--First Asked First Assigned

    public DeliveryRequest assignNextRequest(Vehicle v, HashMap<String, Location> locations)
            throws InsufficientInventoryException {

        if (v == null || v.getStatus() != VehicleStatus.IDLE)
            return null;

        DeliveryRequest req = requestQueue.peek();

        if (req == null)
            return null;

        // Validate warehouse
        Location source = locations.get(req.getSourceNodeId());
        if (!(source instanceof Warehouse))
            throw new RuntimeException("Source node is not a Warehouse: " + req.getSourceNodeId());

        Warehouse wh = (Warehouse) source;

        int stock = wh.getStock(req.getProduct());
        if (stock < req.getQuantity()) {
            throw new InsufficientInventoryException("Not enough stock at warehouse " +
                    wh.getId() + " for request " + req.getRequestId());
        }


        // Remove from queue
        requestQueue.poll();

        // Deduct inventory
        wh.removeItem(req.getProduct(), req.getQuantity());

        // Assign to vehicle
        v.assignRequest(req);
        req.setStatus(RequestStatus.ASSIGNED);

        return req;
    }


    // CANCEL A REQUEST

    public boolean cancelRequest(String requestId) {
        DeliveryRequest req = allRequests.get(requestId);

        if (req == null)
            return false;

        // UPDATED: replaced COMPLETED → DELIVERED
        if (req.getStatus() == RequestStatus.ASSIGNED ||
                req.getStatus() == RequestStatus.DELIVERED)
            return false; // Cannot cancel after assignment or delivery

        requestQueue.remove(req);
        req.setStatus(RequestStatus.CANCELLED);

        return true;
    }


    // OVERRIDE REQUEST

    public boolean overrideRequest(Vehicle vehicle, String requestId, Map<String, Location> locations)
            throws InsufficientInventoryException {

        DeliveryRequest req = allRequests.get(requestId);

        if (req == null)
            return false;

        if (vehicle == null || vehicle.getStatus() != VehicleStatus.IDLE)
            return false;

        if (req.getStatus() != RequestStatus.PENDING)
            return false;

        // Validate inventory before assignment
        Warehouse wh = (Warehouse) locations.get(req.getSourceNodeId());

        int stock = wh.getStock(req.getProduct());
        if (stock < req.getQuantity()) {
            throw new InsufficientInventoryException(
                    "Override Failed: Not enough stock at " + wh.getId()
            );
        }

        // Remove from queue
        requestQueue.remove(req);

        // Deduct inventory
        wh.removeItem(req.getProduct(), req.getQuantity());

        // Assign directly
        vehicle.assignRequest(req);
        req.setStatus(RequestStatus.ASSIGNED);

        return true;
    }


    // GETTERS

    public List<DeliveryRequest> getPendingRequests() {
        return new ArrayList<>(requestQueue);
    }

    public boolean isEmpty() {
        return requestQueue.isEmpty();
    }

    public DeliveryRequest getRequest(String id) {
        return allRequests.get(id);
    }

    public Collection<DeliveryRequest> getAllRequests() {
        return allRequests.values();
    }
    public void printPendingRequests() {
        System.out.println("\n--- Pending Requests ---");
        for (DeliveryRequest r : getPendingRequests()) {
            r.displayInfo();
        }
    }

}
