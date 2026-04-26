import java.util.*;

class Edge {
    int src, dest, weight;

    Edge(int s, int d, int w) {
        src = s;
        dest = d;
        weight = w;
    }
}

class BellmanFord {

    int V, E;
    Edge[] edges;

    BellmanFord(int v, int e) {
        V = v;
        E = e;
        edges = new Edge[e];
    }

    //  Bellman-Ford Algorithm
    void bellmanFord(int src) {

        int[] dist = new int[V];

        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        // Step 1: Relax all edges V-1 times
        for (int i = 1; i < V; i++) {

            for (int j = 0; j < E; j++) {

                int u = edges[j].src;
                int v = edges[j].dest;
                int w = edges[j].weight;

                if (dist[u] != Integer.MAX_VALUE &&
                    dist[u] + w < dist[v]) {

                    dist[v] = dist[u] + w;
                }
            }
        }

        // Step 2: Check for negative weight cycle
        for (int j = 0; j < E; j++) {

            int u = edges[j].src;
            int v = edges[j].dest;
            int w = edges[j].weight;

            if (dist[u] != Integer.MAX_VALUE &&
                dist[u] + w < dist[v]) {

                System.out.println("Graph contains NEGATIVE WEIGHT CYCLE");
                return;
            }
        }

        // Step 3: Print results
        System.out.println("Shortest distances from source " + src + ":");

        for (int i = 0; i < V; i++) {
            System.out.println("Node " + i + " = " + dist[i]);
        }
    }
}

public class BellmanFordAlgorithm79 {
    public static void main(String[] args) {

        int V = 5;
        int E = 8;

        BellmanFord graph = new BellmanFord(V, E);

        // Edge list (u, v, weight)
        graph.edges[0] = new Edge(0, 1, -1);
        graph.edges[1] = new Edge(0, 2, 4);
        graph.edges[2] = new Edge(1, 2, 3);
        graph.edges[3] = new Edge(1, 3, 2);
        graph.edges[4] = new Edge(1, 4, 2);
        graph.edges[5] = new Edge(3, 2, 5);
        graph.edges[6] = new Edge(3, 1, 1);
        graph.edges[7] = new Edge(4, 3, -3);

        graph.bellmanFord(0);
    }
}