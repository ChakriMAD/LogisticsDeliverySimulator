package Algorithms;

import java.util.*;

public class BDSearch {

    // BFS — returns all visited nodes from a starting node
    public static Set<String> BFS(Graph graph, String startNode) {
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        queue.add(startNode);
        visited.add(startNode);

        while (!queue.isEmpty()) {
            String current = queue.poll();

            for (Graph.Edge edge : graph.getNeighbors(current)) {
                String neighbor = edge.getTargetNode();
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }

        return visited;
    }

    // DFS — recursive version
    public static void DFS(Graph graph, String startNode, Set<String> visited) {
        visited.add(startNode);

        for (Graph.Edge edge : graph.getNeighbors(startNode)) {
            String neighbor = edge.getTargetNode();
            if (!visited.contains(neighbor)) {
                DFS(graph, neighbor, visited);
            }
        }
    }

    // DFS wrapper (easy call)
    public static Set<String> DFS(Graph graph, String startNode) {
        Set<String> visited = new HashSet<>();
        DFS(graph, startNode, visited);
        return visited;
    }
}
