import java.util.*;

class Edge {
    int to;
    int weight;

    Edge(int to, int weight) {
        this.to = to;
        this.weight = weight;
    }
}

class WeightedGraph {

    private int V;
    private List<Edge>[] adj;

    // Constructor
    WeightedGraph(int v) {
        V = v;
        adj = new ArrayList[v];

        for (int i = 0; i < v; i++) {
            adj[i] = new ArrayList<>();
        }
    }

    // Add UNDIRECTED weighted edge
    void addEdge(int u, int v, int w) {

        adj[u].add(new Edge(v, w));
        adj[v].add(new Edge(u, w)); // remove this for directed graph
    }

    // Print graph
    void printGraph() {

        for (int i = 0; i < V; i++) {

            System.out.print(i + " = ");

            for (Edge e : adj[i]) {
                System.out.print("(" + e.to + ", w=" + e.weight + ") ");
            }

            System.out.println();
        }
    }

    // BFS traversal (ignores weights)
    void BFS(int start) {

        boolean[] visited = new boolean[V];
        Queue<Integer> q = new LinkedList<>();

        visited[start] = true;
        q.add(start);

        while (!q.isEmpty()) {

            int node = q.poll();
            System.out.print(node + " ");

            for (Edge e : adj[node]) {

                if (!visited[e.to]) {
                    visited[e.to] = true;
                    q.add(e.to);
                }
            }
        }
    }
}


public class WeightedGraph62 {
    public static void main(String[] args) {

        WeightedGraph g = new WeightedGraph(5);

        // Weighted edges
        g.addEdge(0, 1, 10);
        g.addEdge(0, 2, 5);
        g.addEdge(1, 3, 2);
        g.addEdge(2, 3, 8);
        g.addEdge(3, 4, 1);

        System.out.println("Weighted Graph:");
        g.printGraph();

        System.out.println("\nBFS from node 0:");
        g.BFS(0);
    }
}