package Managers;

import Algorithms.Graph;
import CustomExceptions.InsufficientInventoryException;
import Model.*;

import java.util.HashMap;
import java.util.List;

public class SimulatorEngine {

    private final FleetManager fleetManager;
    private final Scheduler scheduler;
    private final Graph graph;
    private final HashMap<String, Location> locations;

    private boolean isRunning;
    private boolean isPaused;
    private int tick;
    private int tickSpeed;

    public SimulatorEngine(FleetManager fleetManager,
                           Scheduler scheduler,
                           Graph graph,
                           HashMap<String, Location> locations) {

        this.fleetManager = fleetManager;
        this.scheduler = scheduler;
        this.graph = graph;
        this.locations = locations;

        this.isRunning = false;
        this.isPaused = false;
        this.tick = 0;
        this.tickSpeed = 1;
    }


    // SIMULATION CONTROL

    public void start() {
        isRunning = true;
        isPaused = false;
        tick = 0;
        System.out.println("Simulation started.");
    }

    public void pause() {
        if (isRunning) {
            isPaused = true;
            System.out.println("Simulation paused.");
        }
    }

    public void resume() {
        if (isRunning) {
            isPaused = false;
            System.out.println("Simulation resumed.");
        }
    }

    public void stop() {
        isRunning = false;
        isPaused = false;
        System.out.println("Simulation stopped.");
    }

    public void setSpeed(int speed) {
        tickSpeed = speed;
        System.out.println("Tick speed set to " + speed);
    }

    public   int getCurrentTick() {
        return getCurrentTick();
    }


    // MAIN SIMULATION LOOP (1 TICK)

    public void step() {
        if (!isRunning || isPaused) return;

        tick++;
        System.out.println("\n>>> TICK " + tick + " <<<");

        assignRequestsToVehicles();
        moveVehiclesAlongPaths();
    }


    // ASSIGN REQUESTS TO IDLE VEHICLES

    private void assignRequestsToVehicles() {
        for (Vehicle v : fleetManager.getAllVehicles()) {

            if (v.getStatus() != VehicleStatus.IDLE)
                continue;

            try {
                DeliveryRequest req = scheduler.assignNextRequest(v, locations);

                if (req != null) {
                    System.out.println("Assigned request " + req.getRequestId()
                            + " → Vehicle " + v.getId());

                    prepareRoute(v, req);
                }
            }
            catch (InsufficientInventoryException e) {
                System.out.println("Assignment failed: " + e.getMessage());
            }
        }
    }

    // Build the movement path for the vehicle
    private void prepareRoute(Vehicle v, DeliveryRequest req) {

        List<String> path = graph.dijkstra(v.getCurrentNodeId(), req.getDestinationNodeId());

        if (path == null || path.size() < 2) {
            System.out.println("No route found for vehicle " + v.getId());
            req.setStatus(RequestStatus.CANCELLED);
            v.setStatus(VehicleStatus.IDLE);
            return;
        }

        v.setPath(path);
        v.setTargetNodeId(req.getDestinationNodeId());

        // initial edge distance
        double firstDist = getDistance(path.get(0), path.get(1));
        v.setRemainingDistance(firstDist);

        System.out.println("Vehicle " + v.getId() + " path: " + path);
    }


    // MOVE VEHICLES ALONG THEIR PATHS

    private void moveVehiclesAlongPaths() {

        for (Vehicle v : fleetManager.getAllVehicles()) {

            if (v.getStatus() != VehicleStatus.MOVING)
                continue;

            double remaining = v.getRemainingDistance() - v.getSpeed();

            while (remaining <= 0) {

                List<String> path = v.getPath();
                int index = v.getPathIndex();

                // move to next node
                String newNode = path.get(index + 1);
                v.updateCurrentNode(newNode);
                v.advancePathIndex();

                // reached destination?
                if (v.getPathIndex() >= path.size() - 1) {
                    v.completeDelivery();
                    System.out.println("Vehicle " + v.getId() + " completed delivery.");
                    return;
                }

                // continue to next edge
                String from = path.get(v.getPathIndex());
                String to = path.get(v.getPathIndex() + 1);

                double nextDist = getDistance(from, to);
                remaining += nextDist;
            }

            v.setRemainingDistance(remaining);
            System.out.println("Vehicle " + v.getId()
                    + " moving → remaining distance: " + remaining);
        }
    }

    public FleetManager getFleetManager() {
        return fleetManager;
    }

    public Scheduler getScheduler() {
        return scheduler;
    }


    // HELPER METHODS

    private double getDistance(String from, String to) {
        for (Graph.Edge e : graph.getNeighbors(from)) {
            if (e.getTargetNode().equals(to))
                return e.getDistance();
        }
        return 0;
    }
}
