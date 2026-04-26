import java.util.*;

class CycleDetectionDFS {

    int V;
    List<List<Integer>> adj;

    CycleDetectionDFS(int v) {
        V = v;
        adj = new ArrayList<>();

        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }
    }

    // Add directed edge
    void addEdge(int u, int v) {
        adj.get(u).add(v);
    }

    // Cycle detection helper
    boolean dfs(int node, boolean[] visited, boolean[] recStack) {

        visited[node] = true;
        recStack[node] = true;

        for (int neighbor : adj.get(node)) {

            // If not visited → go deeper
            if (!visited[neighbor]) {

                if (dfs(neighbor, visited, recStack))
                    return true;
            }

            // If in recursion stack → cycle found
            else if (recStack[neighbor]) {
                return true;
            }
        }

        recStack[node] = false; // backtrack
        return false;
    }

    // Main function
    boolean hasCycle() {

        boolean[] visited = new boolean[V];
        boolean[] recStack = new boolean[V];

        for (int i = 0; i < V; i++) {

            if (!visited[i]) {

                if (dfs(i, visited, recStack))
                    return true;
            }
        }

        return false;
    }
}

public class DFSBased85 {

    public static void main(String[] args) {

        CycleDetectionDFS g = new CycleDetectionDFS(4);

        // Directed graph with cycle
        g.addEdge(0, 1);
        g.addEdge(1, 2);
        g.addEdge(2, 3);
        g.addEdge(3, 1); // cycle here

        if (g.hasCycle()) {
            System.out.println("Graph contains a CYCLE");
        } else {
            System.out.println("Graph does NOT contain a cycle");
        }
    }
}