package Utilities;

import Managers.FleetManager;
import Managers.Scheduler;
import Model.DeliveryRequest;
import Model.Vehicle;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Collection;

public class TxtWriter {

    // Write a simple summary of the simulation to a TXT file
    public static void writeSimulationSummary(String filePath,
                                              FleetManager fleetManager,
                                              Scheduler scheduler) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {

            bw.write("=== Simulation Summary ===");
            bw.newLine();

            // Fleet summary
            bw.write("\n--- Fleet ---\n");
            Collection<Vehicle> vehicles = fleetManager.getAllVehicles();
            for (Vehicle v : vehicles) {
                bw.write("Vehicle " + v.getId()
                        + " | Type: " + v.getType()
                        + " | Node: " + v.getCurrentNodeId()
                        + " | Speed: " + v.getSpeed()
                        + " | Capacity: " + v.getCapacity()
                        + " | Deliveries: " + v.getDeliveriesCompleted()
                        + " | Status: " + v.getStatus());
                bw.newLine();
            }

            // Pending requests
            bw.write("\n--- Pending Requests ---\n");
            for (DeliveryRequest r : scheduler.getPending()) {
                bw.write("Request " + r.getRequestId()
                        + " | From: " + r.getSourceNodeId()
                        + " | To: " + r.getDestinationNodeId()
                        + " | Product: " + r.getProduct()
                        + " | Qty: " + r.getQuantity()
                        + " | Deadline: " + r.getDeadline()
                        + " | Status: " + r.getStatus());
                bw.newLine();
            }

            bw.write("\n=== End of Summary ===");
            bw.newLine();

            System.out.println("Simulation summary written to: " + filePath);

        } catch (IOException e) {
            System.err.println("Error writing simulation summary: " + e.getMessage());
        }
    }
}
