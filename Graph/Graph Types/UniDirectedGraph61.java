import java.util.*;

class UndirectedGraph {

    private int V;
    private LinkedList<Integer>[] adj;

    // Constructor
    UndirectedGraph(int v) {
        V = v;
        adj = new LinkedList[v];

        for (int i = 0; i < v; i++) {
            adj[i] = new LinkedList<>();
        }
    }

    // Add undirected edge u — v
    void addEdge(int u, int v) {

        adj[u].add(v);
        adj[v].add(u); // important for undirected graph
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

    // 🔥 DFS traversal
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

public class UniDirectedGraph61 {
    public static void main(String[] args) {

        UndirectedGraph g = new UndirectedGraph(5);

        // Undirected edges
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