package Algorithms;

import java.util.*;

public class Graph {

    // Map: nodeId -> list of edges (neighbors)
    private Map<String, List<Edge>> adjacencyList;

    public Graph() {
        adjacencyList = new HashMap<>();
    }

    // Add a node to the graph
    public void addNode(String nodeId) {
        adjacencyList.putIfAbsent(nodeId, new ArrayList<>());
    }

    // Add an edge between two nodes
    public void addEdge(String fromNode, String toNode, double distance) {
        adjacencyList.putIfAbsent(fromNode, new ArrayList<>());
        adjacencyList.putIfAbsent(toNode, new ArrayList<>());

        adjacencyList.get(fromNode).add(new Edge(toNode, distance));
        adjacencyList.get(toNode).add(new Edge(fromNode, distance)); // undirected
    }

    // Get neighbors for BFS/DFS
    public List<Edge> getNeighbors(String nodeId) {
        return adjacencyList.getOrDefault(nodeId, new ArrayList<>());
    }

    // A simple inner class to hold neighbor + distance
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
