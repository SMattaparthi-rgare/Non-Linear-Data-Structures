import java.util.*;

class UnweightedGraph {

    private int V;
    private LinkedList<Integer>[] adj;

    // Constructor
    UnweightedGraph(int v) {
        V = v;
        adj = new LinkedList[v];

        for (int i = 0; i < v; i++) {
            adj[i] = new LinkedList<>();
        }
    }

    // Add UNDIRECTED edge
    void addEdge(int u, int v) {

        adj[u].add(v);
        adj[v].add(u); // remove this for directed graph
    }

    // Print graph
    void printGraph() {

        for (int i = 0; i < V; i++) {

            System.out.print(i + " → ");

            for (int node : adj[i]) {
                System.out.print(node + " ");
            }

            System.out.println();
        }
    }

    // BFS traversal
    void BFS(int start) {

        boolean[] visited = new boolean[V];
        Queue<Integer> q = new LinkedList<>();

        visited[start] = true;
        q.add(start);

        while (!q.isEmpty()) {

            int node = q.poll();
            System.out.print(node + " ");

            for (int neighbor : adj[node]) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    q.add(neighbor);
                }
            }
        }
    }

    // DFS traversal
    void DFS(int start) {

        boolean[] visited = new boolean[V];
        dfsUtil(start, visited);
    }

    void dfsUtil(int v, boolean[] visited) {

        visited[v] = true;
        System.out.print(v + " ");

        for (int neighbor : adj[v]) {
            if (!visited[neighbor]) {
                dfsUtil(neighbor, visited);
            }
        }
    }
}

public class UnWeightedGraph63{
    public static void main(String[] args) {

        UnweightedGraph g = new UnweightedGraph(5);

        // Edges (no weights)
        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(2, 3);
        g.addEdge(3, 4);

        System.out.println("Graph:");
        g.printGraph();

        System.out.println("\nBFS from node 0:");
        g.BFS(0);

        System.out.println("\n\nDFS from node 0:");
        g.DFS(0);
    }
}
