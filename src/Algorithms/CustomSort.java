package Algorithms;

import Model.DeliveryRequest;
import Model.Vehicle;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

public class CustomSort {

    // ========================= REQUEST SORTING =========================

    // By deadline (earliest first)
    public static List<DeliveryRequest> sortRequestsByDeadline(List<DeliveryRequest> requests) {
        List<DeliveryRequest> sorted = new ArrayList<>(requests);
        sorted.sort(Comparator.comparing(DeliveryRequest::getDeadline));
        return sorted;
    }

    // By distance (shortest first) – uses precomputedDistance
    public static List<DeliveryRequest> sortRequestsByDistance(List<DeliveryRequest> requests) {
        List<DeliveryRequest> sorted = new ArrayList<>(requests);
        sorted.sort(Comparator.comparingDouble(DeliveryRequest::getPrecomputedDistance));
        return sorted;
    }

    // By quantity (smallest first – change to reversed() if you want largest first)
    public static List<DeliveryRequest> sortRequestsByQuantity(List<DeliveryRequest> requests) {
        List<DeliveryRequest> sorted = new ArrayList<>(requests);
        sorted.sort(Comparator.comparingInt(DeliveryRequest::getQuantity));
        return sorted;
    }

    // ========================= VEHICLE SORTING =========================

    // By speed (fastest first)
    public static List<Vehicle> sortVehiclesBySpeed(Collection<Vehicle> vehicles) {
        List<Vehicle> sorted = new ArrayList<>(vehicles);
        sorted.sort(Comparator.comparingInt(Vehicle::getSpeed).reversed());
        return sorted;
    }

    // By capacity (largest capacity first)
    public static List<Vehicle> sortVehiclesByCapacity(Collection<Vehicle> vehicles) {
        List<Vehicle> sorted = new ArrayList<>(vehicles);
        sorted.sort(Comparator.comparingInt(Vehicle::getCapacity).reversed());
        return sorted;
    }

    // By number of completed deliveries (most deliveries first)
    public static List<Vehicle> sortVehiclesByDeliveryCount(Collection<Vehicle> vehicles) {
        List<Vehicle> sorted = new ArrayList<>(vehicles);
        sorted.sort(Comparator.comparingInt(Vehicle::getDeliveriesCompleted).reversed());
        return sorted;
    }
}
