import java.util.*;

class DijkstraGraph {

    static class Edge {
        int node, weight;

        Edge(int n, int w) {
            node = n;
            weight = w;
        }
    }

    int V;
    List<List<Edge>> adj;

    DijkstraGraph(int v) {
        V = v;
        adj = new ArrayList<>();

        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }
    }

    // Add weighted edge
    void addEdge(int u, int v, int w) {
        adj.get(u).add(new Edge(v, w));
        adj.get(v).add(new Edge(u, w)); // remove for directed graph
    }

    // Dijkstra's Algorithm
    void dijkstra(int src) {

        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[src] = 0;

        PriorityQueue<Edge> pq =
                new PriorityQueue<>(Comparator.comparingInt(e -> e.weight));

        pq.add(new Edge(src, 0));

        while (!pq.isEmpty()) {

            Edge current = pq.poll();
            int u = current.node;

            for (Edge neighbor : adj.get(u)) {

                int v = neighbor.node;
                int weight = neighbor.weight;

                // Relaxation step
                if (dist[u] + weight < dist[v]) {

                    dist[v] = dist[u] + weight;
                    pq.add(new Edge(v, dist[v]));
                }
            }
        }

        // Print shortest distances
        System.out.println("Shortest distances from source " + src + ":");

        for (int i = 0; i < V; i++) {
            System.out.println("Node " + i + " = " + dist[i]);
        }
    }
}

public class DijkstrasAlgorithm78 {
    public static void main(String[] args) {

        DijkstraGraph g = new DijkstraGraph(5);

        // Add edges (u, v, weight)
        g.addEdge(0, 1, 10);
        g.addEdge(0, 2, 3);
        g.addEdge(1, 2, 1);
        g.addEdge(1, 3, 2);
        g.addEdge(2, 1, 4);
        g.addEdge(2, 3, 8);
        g.addEdge(2, 4, 2);
        g.addEdge(3, 4, 7);

        g.dijkstra(0);
    }
}