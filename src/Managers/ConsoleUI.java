package Managers;

import Algorithms.Graph;
import Algorithms.CustomSort;
import Algorithms.BDSearch;
import Model.*;
import Utilities.TxtReader;
import Utilities.TxtWriter;
import Utilities.Logger;

import java.util.*;

public class ConsoleUI {

    private final SimulatorEngine engine;
    private final ScenarioRunner scenarioRunner;
    private final FleetManager fleet;
    private final Scheduler scheduler;
    private final Graph graph;
    private final Map<String, Location> locations;

    private final Scanner scanner = new Scanner(System.in);

    public ConsoleUI(SimulatorEngine engine,
                     ScenarioRunner scenarioRunner,
                     FleetManager fleet,
                     Scheduler scheduler,
                     Graph graph,
                     Map<String, Location> locations) {

        this.engine = engine;
        this.scenarioRunner = scenarioRunner;
        this.fleet = fleet;
        this.scheduler = scheduler;
        this.graph = graph;
        this.locations = locations;
    }


    // MAIN MENU

    public void start() {
        while (true) {
            System.out.println("\n===== SMART LOGISTICS SIMULATOR =====");
            System.out.println("1. Load scenario");
            System.out.println("2. View map & inventory");
            System.out.println("3. Run simulation (interactive)");
            System.out.println("4. User tools (sorting, path explorer)");
            System.out.println("5. Export report");
            System.out.println("6. Exit");
            System.out.println("=====================================");
            System.out.print("Enter choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> loadScenario();
                case "2" -> viewMapInventory();
                case "3" -> runSimulation();
                case "4" -> userTools();
                case "5" -> exportReport();
                case "6" -> {
                    System.out.println("Goodbye!!! Thanks");
                    return;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    // ============================================================
    // 1. LOAD SCENARIO
    // ============================================================
    private void loadScenario() {
        System.out.println("\nAvailable Scenarios:");
        System.out.println("1. UrbanRush");
        System.out.println("2. SparseLongHaul");
        System.out.println("3. PeakSurge");
        System.out.print("Select scenario: ");

        String choice = scanner.nextLine().trim();

        String folder = switch (choice) {
            case "1" -> "resources/scenarios/UrbanRush/";
            case "2" -> "resources/scenarios/SparseLongHaul/";
            case "3" -> "resources/scenarios/PeakSurge/";
            default -> null;
        };

        if (folder == null) {
            System.out.println("Invalid scenario.");
            return;
        }

        TxtReader reader = new TxtReader(graph, fleet, scheduler, locations);

        try {
            reader.loadScenario(folder);
            System.out.println("Scenario loaded successfully.");
        } catch (Exception e) {
            System.out.println("Error loading scenario: " + e.getMessage());
        }
    }


    // 2. SHOW LOCATIONS + INVENTORY

    private void viewMapInventory() {
        System.out.println("\n===== NETWORK MAP =====");

        for (String node : graph.getAdjacencyList().keySet()) {
            System.out.println("Node: " + node);
        }

        System.out.println("\n===== WAREHOUSE INVENTORY =====");
        for (Location loc : locations.values()) {
            if (loc instanceof Warehouse wh) {
                wh.displayInfo();
            }
        }
    }


    // 3. INTERACTIVE SIMULATION MODE

    private void runSimulation() {
        System.out.println("\nEntering simulation mode...");
        printSimulationHelp();

        while (true) {
            System.out.print("\n> ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) continue;

            String[] parts = input.split(" ");
            String cmd = parts[0].toLowerCase();

            switch (cmd) {

                case "help" -> printSimulationHelp();

                case "start" -> engine.start();

                case "pause" -> engine.pause();

                case "resume" -> engine.resume();

                case "step" -> engine.step();

                case "speed" -> {
                    if (parts.length == 2) {
                        try {
                            engine.setSpeed(Integer.parseInt(parts[1]));
                        } catch (Exception e) {
                            System.out.println("Invalid speed value.");
                        }
                    } else {
                        System.out.println("Usage: speed <ticks/sec>");
                    }
                }

                case "status" -> {
                    fleet.printFleetStatus();
                    scheduler.printPendingRequests();
                }

                case "override" -> {
                    if (parts.length == 3) {
                        String vehicleId = parts[1];
                        String requestId = parts[2];

                        try {
                            boolean ok = scheduler.overrideRequest(
                                    fleet.getVehicle(vehicleId),
                                    requestId,
                                    locations
                            );
                            System.out.println(ok ? "Override successful" : "Override failed");
                        } catch (CustomExceptions.InsufficientInventoryException e) {
                            System.out.println("Override failed: " + e.getMessage());
                        }
                    } else {
                        System.out.println("Usage: override <vehicleId> <requestId>");
                    }
                }

                case "cancel" -> {
                    if (parts.length == 2) {
                        String requestId = parts[1];
                        boolean ok = scheduler.cancelRequest(requestId);
                        System.out.println(ok ? "Request cancelled." : "Cancel failed.");
                    } else {
                        System.out.println("Usage: cancel <requestId>");
                    }
                }

                case "findlog" -> {
                    if (parts.length == 2) {
                        Logger.findInLog(parts[1]);   // keyword
                    } else {
                        System.out.println("Usage: findlog <keyword>");
                    }
                }

                case "replay" -> {
                    if (parts.length == 2) {
                        Logger.replay(parts[1]);      // logfile path
                    } else {
                        System.out.println("Usage: replay <logfile>");
                    }
                }

                case "exit" -> {
                    System.out.println("Leaving simulation mode.");
                    return;
                }

                default -> System.out.println("Unknown command. Type 'help'.");
            }
        }
    }

    // Show simulation help
    private void printSimulationHelp() {
        System.out.println("""
                Simulation Commands:
                help
                start
                pause
                resume
                step
                speed <ticks/sec>
                status
                override <vehicleId> <requestId>
                cancel <requestId>
                findlog <keyword>
                replay <logfile>
                exit
                """);
    }


    // 4. USER TOOLS MENU

    private void userTools() {
        userToolsMenu();
    }

    private void userToolsMenu() {
        while (true) {
            System.out.println("\n===== USER TOOLS =====");
            System.out.println("1. Path Explorer (BFS/DFS)");
            System.out.println("2. Sort Requests");
            System.out.println("3. Rank Vehicles");
            System.out.println("4. Back");
            System.out.print("Choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> pathExplorer();
                case "2" -> sortRequestsTool();
                case "3" -> vehicleRankingTool();
                case "4" -> { return; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    // ========== USER TOOL 1: PATH EXPLORER ==========
    private void pathExplorer() {
        System.out.print("Enter start node: ");
        String start = scanner.nextLine().trim();

        System.out.print("Enter destination node: ");
        String end = scanner.nextLine().trim();

        List<String> route = graph.dijkstra(start, end);

        if (route == null) System.out.println("No route found.");
        else System.out.println("Route: " + route);
    }

    // ========== USER TOOL 2: SORT REQUESTS ==========
    private void sortRequestsTool() {
        List<DeliveryRequest> list = new ArrayList<>(scheduler.getAllRequests());

        System.out.println("\nSort by:");
        System.out.println("1. Deadline");
        System.out.println("2. Distance (precomputed)");
        System.out.println("3. Quantity");
        System.out.print("Choice: ");

        String c = scanner.nextLine().trim();

        switch (c) {
            case "1" -> CustomSort.sortRequestsByDeadline(list);
            case "2" -> CustomSort.sortRequestsByDistance(list);
            case "3" -> CustomSort.sortRequestsByQuantity(list);
            default -> {
                System.out.println("Invalid sort mode.");
                return;
            }
        }

        System.out.println("Sorted Requests:");
        for (DeliveryRequest r : list) r.displayInfo();
    }

    // ========== USER TOOL 3: VEHICLE RANKING ==========
    private void vehicleRankingTool() {
        List<Vehicle> list = new ArrayList<>(fleet.getAllVehicles());

        System.out.println("""
                Sort Vehicles By:
                1. Speed
                2. Capacity
                3. Deliveries Completed
                """);

        System.out.print("Choice: ");
        String c = scanner.nextLine().trim();

        switch (c) {
            case "1" -> CustomSort.sortVehiclesBySpeed(list);
            case "2" -> CustomSort.sortVehiclesByCapacity(list);
            case "3" -> CustomSort.sortVehiclesByDeliveryCount(list);
            default -> {
                System.out.println("Invalid option.");
                return;
            }
        }

        for (Vehicle v : list) v.displayInfo();
    }


    // 5. EXPORT REPORT

    private void exportReport() {
        TxtWriter.writeSimulationSummary(
                "run-report.txt",
                fleet,
                scheduler
        );
        System.out.println("Report exported as run-report.txt");
    }
}
