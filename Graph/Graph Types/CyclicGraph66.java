import java.util.*;

class CyclicGraph {

    private int V;
    private LinkedList<Integer>[] adj;

    CyclicGraph(int v) {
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

    // DFS utility for cycle detection
    boolean dfs(int v, boolean[] visited, int parent) {

        visited[v] = true;

        for (int neighbor : adj[v]) {

            if (!visited[neighbor]) {

                if (dfs(neighbor, visited, v))
                    return true;

            } else if (neighbor != parent) {
                // Cycle detected
                return true;
            }
        }

        return false;
    }

    // Check cycle in graph
    boolean isCyclic() {

        boolean[] visited = new boolean[V];

        for (int i = 0; i < V; i++) {

            if (!visited[i]) {
                if (dfs(i, visited, -1))
                    return true;
            }
        }

        return false;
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

public class CyclicGraph66 {
    public static void main(String[] args) {

        CyclicGraph g = new CyclicGraph(4);

        // Create cycle
        g.addEdge(0, 1);
        g.addEdge(1, 2);
        g.addEdge(2, 3);
        g.addEdge(3, 0);

        System.out.println("Graph:");
        g.printGraph();

        if (g.isCyclic()) {
            System.out.println("\nGraph contains a CYCLE");
        } else {
            System.out.println("\nGraph is ACYCLIC");
        }
    }
}