package Managers;
import java.util.Collection;


import Model.Vehicle;
import Model.VehicleStatus;

import java.util.HashMap;


public class FleetManager {

    private HashMap<String, Vehicle> vehicles;

    public FleetManager() {
        vehicles = new HashMap<>();
    }

    // Add Vehicle
    public void addVehicle(Vehicle v) {
        vehicles.put(v.getId(), v);
    }

    // Get Vehicle by ID
    public Vehicle getVehicleById(String id) {
        return vehicles.get(id);
    }
    // Get a vehicle by its ID
    public Vehicle getVehicle(String id) {
        return vehicles.get(id);
    }


    // Find available (IDLE) vehicle
    public Vehicle getAvailableVehicle() {
        for (Vehicle v : vehicles.values()) {
            if (v.getStatus() == VehicleStatus.IDLE) {
                return v;
            }
        }
        return null; // no available vehicle
    }

    // Mark vehicle (MOVING)
    public void setVehicleBusy(String id) {
        Vehicle v = vehicles.get(id);
        if (v != null) {
            v.setStatus(VehicleStatus.MOVING);
        }
    }

    // Mark vehicle (IDLE)
    public void setVehicleIdle(String id) {
        Vehicle v = vehicles.get(id);
        if (v != null) {
            v.setStatus(VehicleStatus.IDLE);
        }
    }


//Display all Vehicles
    public void displayAllVehicles() {
        for (Vehicle v : vehicles.values()) {
            v.displayInfo();
        }
    }


    //Return all the Vehicles
    public Collection<Vehicle> getAllVehicles() {
        return vehicles.values();
    }
    public void printFleetStatus() {
        System.out.println("\n--- Fleet Status ---");
        for (Vehicle v : vehicles.values()) {
            v.displayInfo();
        }
    }






}
