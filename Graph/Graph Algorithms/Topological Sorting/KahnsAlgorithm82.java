import java.util.*;

class TopologicalSort {

    int V;
    List<List<Integer>> adj;

    TopologicalSort(int v) {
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

    // Kahn's Algorithm (BFS)
    void topoSort() {

        int[] indegree = new int[V];

        // Step 1: Compute indegree
        for (int i = 0; i < V; i++) {
            for (int node : adj.get(i)) {
                indegree[node]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();

        // Step 2: Add nodes with 0 indegree
        for (int i = 0; i < V; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        List<Integer> result = new ArrayList<>();

        // Step 3: Process queue
        while (!q.isEmpty()) {

            int node = q.poll();
            result.add(node);

            for (int neighbor : adj.get(node)) {

                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    q.add(neighbor);
                }
            }
        }

        // Step 4: Check cycle
        if (result.size() != V) {
            System.out.println("Graph has a CYCLE → Topological sort not possible");
            return;
        }

        System.out.println("Topological Order:");
        for (int x : result) {
            System.out.print(x + " ");
        }
    }
}

public class KahnsAlgorithm82 {
    public static void main(String[] args) {

        TopologicalSort g = new TopologicalSort(6);

        // Directed edges (DAG)
        g.addEdge(5, 2);
        g.addEdge(5, 0);
        g.addEdge(4, 0);
        g.addEdge(4, 1);
        g.addEdge(2, 3);
        g.addEdge(3, 1);

        g.topoSort();
    }
}
