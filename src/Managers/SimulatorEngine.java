package Managers;

import Model.Vehicle;
import Model.VehicleStatus;
import Model.DeliveryRequest;
import Managers.FleetManager;
import Managers.Scheduler;

public class SimulatorEngine {

    private FleetManager fleetManager;
    private Scheduler scheduler;

    private boolean isRunning;
    private boolean isPaused;
    private int tick;
    private int tickSpeed; // ticks per second

    public SimulatorEngine(FleetManager fleetManager, Scheduler scheduler) {
        this.fleetManager = fleetManager;
        this.scheduler = scheduler;

        this.isRunning = false;
        this.isPaused = false;
        this.tick = 0;
        this.tickSpeed = 1; // default 1 tick per second
    }

    // Start simulation
    public void start() {
        isRunning = true;
        isPaused = false;
        System.out.println("Simulation started...");
    }

    // Pause simulation
    public void pause() {
        isPaused = true;
        System.out.println("Simulation paused.");
    }

    // Resume simulation
    public void resume() {
        isPaused = false;
        System.out.println("Simulation resumed.");
    }

    // Stop simulation completely
    public void stop() {
        isRunning = false;
        System.out.println("Simulation stopped.");
    }

    // Manually execute 1 tick
    public void step() {
        if (!isPaused && isRunning) {
            runTick();
        }
    }

    // Set tick speed (ticks per second)
    public void setSpeed(int speed) {
        this.tickSpeed = speed;
        System.out.println("Tick speed set to " + speed + " ticks/sec");
    }

    // One tick of simulation
    private void runTick() {
        tick++;
        System.out.println("\n>>> Tick " + tick + " <<<");

        // 1. Assign requests to available vehicles
        assignRequestsToVehicles();

        // 2. Move all vehicles
        updateVehicleMovement();

        // 3. Check for completed deliveries
        checkDeliveries();

        // future: log events, update distances, handle scenario-run commands
    }

    private void assignRequestsToVehicles() {
        for (Vehicle v : fleetManager.getAllVehicles()) {
            if (v.getStatus() == VehicleStatus.IDLE) {
                DeliveryRequest assigned = scheduler.assignNextRequest(v);
                if (assigned != null) {
                    System.out.println("Assigned Request " + assigned.getRequestId()
                            + " to Vehicle " + v.getId());
                }
            }
        }
    }

    private void updateVehicleMovement() {
        // Placeholder logic - real movement handled later when Graph is ready
        for (Vehicle v : fleetManager.getAllVehicles()) {
            if (v.getStatus() == VehicleStatus.MOVING) {
                System.out.println("Vehicle " + v.getId() + " is moving...");
            }
        }
    }

    private void checkDeliveries() {
        // Placeholder - real logic added after Graph + distances
        for (Vehicle v : fleetManager.getAllVehicles()) {
            if (v.getStatus() == VehicleStatus.MOVING) {
                // fake immediate completion for now
                v.completeDelivery();
                System.out.println("Vehicle " + v.getId() + " completed a delivery.");
            }
        }
    }

    // For tracking state
    public boolean isRunning() {
        return isRunning;
    }

    public boolean isPaused() {
        return isPaused;
    }

    public int getCurrentTick() {
        return tick;
    }
}
