import java.util.*;

class PrimMST {

    static class Edge {
        int node, weight;

        Edge(int n, int w) {
            node = n;
            weight = w;
        }
    }

    int V;
    List<List<Edge>> adj;

    PrimMST(int v) {
        V = v;
        adj = new ArrayList<>();

        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }
    }

    // Add undirected edge
    void addEdge(int u, int v, int w) {
        adj.get(u).add(new Edge(v, w));
        adj.get(v).add(new Edge(u, w));
    }

    // Prim's Algorithm
    void primMST() {

        boolean[] visited = new boolean[V];

        PriorityQueue<Edge> pq =
                new PriorityQueue<>(Comparator.comparingInt(e -> e.weight));

        // Start from node 0
        pq.add(new Edge(0, 0));

        int totalCost = 0;

        System.out.println("Edges in MST:");

        while (!pq.isEmpty()) {

            Edge current = pq.poll();
            int node = current.node;

            if (visited[node])
                continue;

            visited[node] = true;
            totalCost += current.weight;

            // Explore neighbors
            for (Edge neighbor : adj.get(node)) {

                if (!visited[neighbor.node]) {
                    pq.add(new Edge(neighbor.node, neighbor.weight));
                }
            }

            System.out.println("Selected node: " + node + " with cost: " + current.weight);
        }

        System.out.println("Total MST Cost: " + totalCost);
    }
}


public class PrismAlgorithm77 {
    public static void main(String[] args) {

        PrimMST graph = new PrimMST(4);

        // Add edges (u, v, weight)
        graph.addEdge(0, 1, 10);
        graph.addEdge(0, 2, 6);
        graph.addEdge(0, 3, 5);
        graph.addEdge(1, 3, 15);
        graph.addEdge(2, 3, 4);

        graph.primMST();
    }
}