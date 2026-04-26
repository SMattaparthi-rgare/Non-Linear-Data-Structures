import java.util.*;

class StronglyConnectedGraph {

    private int V;
    private LinkedList<Integer>[] adj;

    StronglyConnectedGraph(int v) {
        V = v;
        adj = new LinkedList[v];

        for (int i = 0; i < v; i++) {
            adj[i] = new LinkedList<>();
        }
    }

    // Add directed edge
    void addEdge(int u, int v) {
        adj[u].add(v);
    }

    // DFS traversal
    void DFS(int v, boolean[] visited) {
        visited[v] = true;

        for (int neighbor : adj[v]) {
            if (!visited[neighbor]) {
                DFS(neighbor, visited);
            }
        }
    }

    // Check if all nodes visited
    boolean allVisited(boolean[] visited) {
        for (boolean v : visited) {
            if (!v) return false;
        }
        return true;
    }

    // Create transpose (reverse graph)
    StronglyConnectedGraph getTranspose() {

        StronglyConnectedGraph gT = new StronglyConnectedGraph(V);

        for (int i = 0; i < V; i++) {
            for (int neighbor : adj[i]) {
                gT.adj[neighbor].add(i);
            }
        }

        return gT;
    }

    // Check Strong Connectivity
    boolean isStronglyConnected() {

        boolean[] visited = new boolean[V];

        // Step 1: DFS from node 0
        DFS(0, visited);

        if (!allVisited(visited))
            return false;

        // Step 2: Reverse graph
        StronglyConnectedGraph gr = getTranspose();

        Arrays.fill(visited, false);

        // Step 3: DFS again on reversed graph
        gr.DFS(0, visited);

        return allVisited(visited);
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


public class StronglyConnectedGraph71 {

    public static void main(String[] args) {

        StronglyConnectedGraph g = new StronglyConnectedGraph(4);

        // Strongly connected example
        g.addEdge(0, 1);
        g.addEdge(1, 2);
        g.addEdge(2, 3);
        g.addEdge(3, 0);

        System.out.println("Graph:");
        g.printGraph();

        if (g.isStronglyConnected()) {
            System.out.println("\nGraph is STRONGLY CONNECTED");
        } else {
            System.out.println("\nGraph is NOT STRONGLY CONNECTED");
        }
    }
}