import java.util.*;

class GraphDFS {

    private int V;
    private LinkedList<Integer>[] adj;

    // Constructor
    GraphDFS(int v) {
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

    // DFS traversal (recursive)
    void DFS(int start) {

        boolean[] visited = new boolean[V];

        System.out.println("DFS Traversal:");
        dfsUtil(start, visited);
    }

    // Utility function
    void dfsUtil(int node, boolean[] visited) {

        visited[node] = true;
        System.out.print(node + " ");

        for (int neighbor : adj[node]) {

            if (!visited[neighbor]) {
                dfsUtil(neighbor, visited);
            }
        }
    }

    // 🔥 Print graph
    void printGraph() {

        for (int i = 0; i < V; i++) {
            System.out.print(i + " → ");

            for (int node : adj[i]) {
                System.out.print(node + " ");
            }

            System.out.println();
        }
    }
}

public class DepthFirstSearch75 {
    public static void main(String[] args) {

        GraphDFS g = new GraphDFS(5);

        // 🔥 Add edges
        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(1, 4);

        System.out.println("Graph:");
        g.printGraph();

        System.out.println();

        g.DFS(0);
    }
}