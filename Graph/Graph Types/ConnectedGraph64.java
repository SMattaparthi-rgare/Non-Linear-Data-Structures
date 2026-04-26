import java.util.*;

class ConnectedGraph {

    private int V;
    private LinkedList<Integer>[] adj;

    ConnectedGraph(int v) {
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

    // DFS traversal
    void DFSUtil(int v, boolean[] visited) {

        visited[v] = true;

        for (int neighbor : adj[v]) {
            if (!visited[neighbor]) {
                DFSUtil(neighbor, visited);
            }
        }
    }

    // Check if graph is connected
    boolean isConnected() {

        boolean[] visited = new boolean[V];

        // start DFS from node 0
        DFSUtil(0, visited);

        // check if all visited
        for (boolean v : visited) {
            if (!v)
                return false;
        }

        return true;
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

public class ConnectedGraph64 {
    public static void main(String[] args) {

        ConnectedGraph g = new ConnectedGraph(5);

        // Create connected graph
        g.addEdge(0, 1);
        g.addEdge(1, 2);
        g.addEdge(2, 3);
        g.addEdge(3, 4);

        System.out.println("Graph:");
        g.printGraph();

        if (g.isConnected()) {
            System.out.println("\nGraph is CONNECTED");
        } else {
            System.out.println("\nGraph is NOT CONNECTED");
        }
    }
}