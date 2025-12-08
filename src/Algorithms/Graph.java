package Algorithms;

import java.util.*;

public class Graph {

    // Map: nodeId -> list of edges (neighbors)
    private Map<String, List<Edge>> adjacencyList;

    public Graph() {
        adjacencyList = new HashMap<>();
    }
    public Map<String, List<Edge>> getAdjacencyList() {
        return adjacencyList;
    }

    // Add a node to the graph
    public void addNode(String nodeId) {
        adjacencyList.putIfAbsent(nodeId, new ArrayList<>());
    }

    // Add an edge between two nodes (UNDIRECTED GRAPH)
    public void addEdge(String fromNode, String toNode, double distance) {
        adjacencyList.putIfAbsent(fromNode, new ArrayList<>());
        adjacencyList.putIfAbsent(toNode, new ArrayList<>());

        adjacencyList.get(fromNode).add(new Edge(toNode, distance));
        adjacencyList.get(toNode).add(new Edge(fromNode, distance));
    }

    // Get neighbors for BFS/Dijkstra
    public List<Edge> getNeighbors(String nodeId) {
        return adjacencyList.getOrDefault(nodeId, new ArrayList<>());
    }

    // ============================================================
    // DIJKSTRA — shortest path start → goal
    // Returns List<String> of nodeIds representing the path
    // ============================================================
    public List<String> dijkstra(String start, String goal) {

        if (!adjacencyList.containsKey(start) || !adjacencyList.containsKey(goal)) {
            return null; // nodes don't exist
        }

        if (start.equals(goal)) {
            return List.of(start);
        }

        Map<String, Double> dist = new HashMap<>();
        Map<String, String> prev = new HashMap<>();
        Set<String> visited = new HashSet<>();

        PriorityQueue<NodeDist> pq =
                new PriorityQueue<>(Comparator.comparingDouble(n -> n.distance));

        pq.add(new NodeDist(start, 0));
        dist.put(start, 0.0);

        while (!pq.isEmpty()) {

            NodeDist current = pq.poll();

            if (visited.contains(current.nodeId))
                continue;

            visited.add(current.nodeId);

            if (current.nodeId.equals(goal))
                break;

            for (Edge edge : getNeighbors(current.nodeId)) {
                String neighbor = edge.getTargetNode();
                double edgeDistance = edge.getDistance();

                double newDist = current.distance + edgeDistance;

                if (newDist < dist.getOrDefault(neighbor, Double.POSITIVE_INFINITY)) {
                    dist.put(neighbor, newDist);
                    prev.put(neighbor, current.nodeId);
                    pq.add(new NodeDist(neighbor, newDist));
                }
            }
        }

        if (!dist.containsKey(goal)) {
            return null; // no path found
        }

        // reconstruct path (goal → start)
        LinkedList<String> path = new LinkedList<>();
        String step = goal;

        while (step != null) {
            path.addFirst(step);
            step = prev.get(step);
        }

        return path;
    }

    // ============================================================
    // Helper class for priority queue
    // ============================================================
    private static class NodeDist {
        String nodeId;
        double distance;

        NodeDist(String nodeId, double distance) {
            this.nodeId = nodeId;
            this.distance = distance;
        }
    }

    // ============================================================
    // Edge class — already existed in your file
    // ============================================================
    public static class Edge {
        private String targetNode;
        private double distance;

        public Edge(String targetNode, double distance) {
            this.targetNode = targetNode;
            this.distance = distance;
        }

        public String getTargetNode() {
            return targetNode;
        }

        public double getDistance() {
            return distance;
        }
    }
}
