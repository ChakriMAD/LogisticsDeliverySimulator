package Utilities;

import Algorithms.Graph;
import CustomExceptions.InvalidFileFormatException;
import Managers.FleetManager;
import Managers.Scheduler;
import Model.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class TxtReader {

    private final Graph graph;
    private final FleetManager fleetManager;
    private final Scheduler scheduler;

    // Stores Depot, Warehouse, Customer objects
    private final Map<String, Location> locations = new HashMap<>();

    public TxtReader(Graph graph, FleetManager fleetManager, Scheduler scheduler, Map<String, Location> locations) {
        this.graph = graph;
        this.fleetManager = fleetManager;
        this.scheduler = scheduler;
    }

    // Load entire scenario folder
    public void loadScenario(String folderPath) throws Exception {
        loadNodes(folderPath + "/nodes.txt");
        loadEdges(folderPath + "/edges.txt");
        loadInventory(folderPath + "/inventory.txt");
        loadRequests(folderPath + "/requests.txt");
        loadVehicles(folderPath + "/vehicles.txt");
        loadScenarioRun(folderPath + "/scenario-run.txt");

        System.out.println("Scenario loaded successfully from " + folderPath);
    }

    // ================
    // NODES.TXT
    // ================
    private void loadNodes(String filePath) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String line;

        while ((line = br.readLine()) != null) {
            String[] p = line.split(";");
            if (p.length != 3)
                throw new InvalidFileFormatException("nodes.txt must be: NodeID;Type;Name");

            String id = p[0];
            String type = p[1].trim().toUpperCase();
            String name = p[2].trim();

            Location loc;
            switch (type) {
                case "DEPOT" -> loc = new Depot(id, name);
                case "WAREHOUSE" -> loc = new Warehouse(id, name);
                case "CUSTOMER" -> loc = new Customer(id, name);
                default -> throw new InvalidFileFormatException("Unknown node type: " + type);
            }

            locations.put(id, loc);
            graph.addNode(id);
        }

        br.close();
    }

    // ================
    // EDGES.TXT
    // ================
    private void loadEdges(String filePath) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String line;

        while ((line = br.readLine()) != null) {
            String[] p = line.split(";");
            if (p.length != 3)
                throw new InvalidFileFormatException("edges.txt must be: Node1;Node2;Distance");

            String from = p[0].trim();
            String to = p[1].trim();
            double distance = Double.parseDouble(p[2]);

            graph.addEdge(from, to, distance);
        }

        br.close();
    }

    // ================
    // INVENTORY.TXT
    // ================
    private void loadInventory(String filePath) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String line;

        while ((line = br.readLine()) != null) {
            String[] p = line.split(";");
            if (p.length != 3)
                throw new InvalidFileFormatException("inventory.txt must be: WarehouseID;Product;Qty");

            String warehouseId = p[0].trim();
            String product = p[1].trim();
            int qty = Integer.parseInt(p[2]);

            Location loc = locations.get(warehouseId);

            if (!(loc instanceof Warehouse))
                throw new InvalidFileFormatException("Inventory assigned to non-warehouse: " + warehouseId);

            Warehouse wh = (Warehouse) loc;
            wh.addItem(product, qty);
        }

        br.close();
    }

    // ================
    // REQUESTS.TXT
    // ================
    private void loadRequests(String filePath) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String line;

        while ((line = br.readLine()) != null) {
            String[] p = line.split(";");
            if (p.length != 6)
                throw new InvalidFileFormatException("requests.txt must be: ReqID;Source;Dest;Product;Qty;Deadline");

            DeliveryRequest dr = new DeliveryRequest(
                    p[0].trim(),
                    p[1].trim(),
                    p[2].trim(),
                    p[3].trim(),
                    Integer.parseInt(p[4]),
                    LocalDate.parse(p[5])
            );

            scheduler.addRequest(dr);
        }

        br.close();
    }

    // ================
    // VEHICLES.TXT
    // ================
    private void loadVehicles(String filePath) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String line;

        while ((line = br.readLine()) != null) {
            String[] p = line.split(";");
            if (p.length != 5)
                throw new InvalidFileFormatException("vehicles.txt must be: ID;Type;Start;Speed;Capacity");

            String id = p[0].trim();
            String type = p[1].trim().toUpperCase();
            String start = p[2].trim();
            int speed = Integer.parseInt(p[3]);
            int cap = Integer.parseInt(p[4]);

            switch (type) {
                case "TRUCK" ->
                        fleetManager.addVehicle(new Truck(id, start, speed, cap));
                case "VAN" ->
                        fleetManager.addVehicle(new Van(id, start, speed, cap));
                default ->
                        throw new InvalidFileFormatException("Unknown vehicle type: " + type);
            }
        }

        br.close();
    }

    // ================
    // SCENARIO-RUN.TXT
    // Just parse key=value
    // ================
    private void loadScenarioRun(String filePath) {
        // You will integrate this into SimulationEngine control later
    }

    // Expose location map
    public Map<String, Location> getLocations() {
        return locations;
    }
}
