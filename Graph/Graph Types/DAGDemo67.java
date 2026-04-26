import java.util.*;

class DAG {

    private int V;
    private LinkedList<Integer>[] adj;

    DAG(int v) {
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

    // DFS cycle detection
    boolean dfs(int v, boolean[] visited, boolean[] recStack) {

        visited[v] = true;
        recStack[v] = true;

        for (int neighbor : adj[v]) {

            if (!visited[neighbor]) {
                if (dfs(neighbor, visited, recStack))
                    return true;
            } else if (recStack[neighbor]) {
                return true; // cycle found
            }
        }

        recStack[v] = false;
        return false;
    }

    // Check DAG
    boolean isDAG() {

        boolean[] visited = new boolean[V];
        boolean[] recStack = new boolean[V];

        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                if (dfs(i, visited, recStack))
                    return false; // cycle exists → not DAG
            }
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

public class DAGDemo67 {
    public static void main(String[] args) {

        DAG g = new DAG(6);

        // DAG edges
        g.addEdge(5, 2);
        g.addEdge(5, 0);
        g.addEdge(4, 0);
        g.addEdge(4, 1);
        g.addEdge(2, 3);
        g.addEdge(3, 1);

        System.out.println("Graph:");
        g.printGraph();

        if (g.isDAG()) {
            System.out.println("\nGraph is a DAG (Acyclic)");
        } else {
            System.out.println("\nGraph contains a cycle (NOT a DAG)");
        }
    }
}