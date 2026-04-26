import java.util.*;

class GraphBFS {

    private int V;
    private LinkedList<Integer>[] adj;

    // Constructor
    GraphBFS(int v) {
        V = v;
        adj = new LinkedList[v];

        for (int i = 0; i < v; i++) {
            adj[i] = new LinkedList<>();
        }
    }

    // Add UNDIRECTED edge
    void addEdge(int u, int v) {
        adj[u].add(v);
        adj[v].add(u);
    }

    // BFS traversal
    void BFS(int start) {

        boolean[] visited = new boolean[V];
        Queue<Integer> q = new LinkedList<>();

        // Start node
        visited[start] = true;
        q.add(start);

        System.out.println("BFS Traversal:");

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

public class BreadthFirstSearch74 {
    public static void main(String[] args) {

        GraphBFS g = new GraphBFS(5);

        // Add edges
        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(1, 4);

        System.out.println("Graph:");
        g.printGraph();

        System.out.println();

        g.BFS(0);
    }
}