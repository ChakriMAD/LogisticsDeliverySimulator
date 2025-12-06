package Managers;
import java.util.Collection;


import Model.Vehicle;
import Model.VehicleStatus;

import java.util.HashMap;
import java.util.Map;

public class FleetManager {

    private Map<String, Vehicle> vehicles;

    public FleetManager() {
        vehicles = new HashMap<>();
    }

    // Add a vehicle to the system
    public void addVehicle(Vehicle vehicle) {
        vehicles.put(vehicle.getId(), vehicle);
    }

    // Get a vehicle by ID
    public Vehicle getVehicleById(String id) {
        return vehicles.get(id);
    }

    // Get the next available (IDLE) vehicle
    public Vehicle getAvailableVehicle() {
        for (Vehicle v : vehicles.values()) {
            if (v.getStatus() == VehicleStatus.IDLE) {
                return v;
            }
        }
        return null; // no available vehicle
    }

    // Mark vehicle as busy
    public void setVehicleBusy(String id) {
        Vehicle v = vehicles.get(id);
        if (v != null) {
            v.setStatus(VehicleStatus.MOVING);
        }
    }

    // Mark vehicle as idle
    public void setVehicleIdle(String id) {
        Vehicle v = vehicles.get(id);
        if (v != null) {
            v.setStatus(VehicleStatus.IDLE);
        }
    }

    // Print all vehicles (optional but useful)
    public void displayAllVehicles() {
        for (Vehicle v : vehicles.values()) {
            v.displayInfo();
        }
    }
    public Collection<Vehicle> getAllVehicles() {
        return vehicles.values();
    }

}
