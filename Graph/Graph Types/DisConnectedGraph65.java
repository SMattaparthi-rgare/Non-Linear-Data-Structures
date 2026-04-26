import java.util.*;

class DisconnectedGraph {

    private int V;
    private LinkedList<Integer>[] adj;

    DisconnectedGraph(int v) {
        V = v;
        adj = new LinkedList[v];

        for (int i = 0; i < v; i++) {
            adj[i] = new LinkedList<>();
        }
    }

    // Add undirected edge
    void addEdge(int u, int v) {
        adj[u].add(v);
        adj[v].add(u);
    }

    // DFS
    void DFS(int v, boolean[] visited) {

        visited[v] = true;

        for (int neighbor : adj[v]) {
            if (!visited[neighbor]) {
                DFS(neighbor, visited);
            }
        }
    }

    // Count connected components
    int countComponents() {

        boolean[] visited = new boolean[V];
        int count = 0;

        for (int i = 0; i < V; i++) {

            if (!visited[i]) {
                DFS(i, visited);
                count++; // new component found
            }
        }

        return count;
    }

    // Check if disconnected
    boolean isDisconnected() {
        return countComponents() > 1;
    }

    // Print graph
    void printGraph() {

        for (int i = 0; i < V; i++) {
            System.out.print(i + " = ");
            for (int node : adj[i]) {
                System.out.print(node + " ");
            }
            System.out.println();
        }
    }
}

public class DisConnectedGraph65 {
    public static void main(String[] args) {

        DisconnectedGraph g = new DisconnectedGraph(7);

        // Component 1
        g.addEdge(0, 1);
        g.addEdge(1, 2);

        // Component 2
        g.addEdge(3, 4);

        // Component 3
        g.addEdge(5, 6);

        System.out.println("Graph:");
        g.printGraph();

        int components = g.countComponents();

        System.out.println("\nNumber of components: " + components);

        if (g.isDisconnected()) {
            System.out.println("Graph is DISCONNECTED");
        } else {
            System.out.println("Graph is CONNECTED");
        }
    }
}