import java.util.*;

class DirectedGraph {

    private int V;
    private LinkedList<Integer>[] adj;

    // Constructor
    DirectedGraph(int v) {
        V = v;
        adj = new LinkedList[v];

        for (int i = 0; i < v; i++) {
            adj[i] = new LinkedList<>();
        }
    }

    // Add directed edge u → v
    void addEdge(int u, int v) {
        adj[u].add(v);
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


public class DirectedGraph60 {
    public static void main(String[] args) {

        DirectedGraph g = new DirectedGraph(5);

        // Directed edges
        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(2, 3);
        g.addEdge(3, 4);

        System.out.println("Graph:");
        g.printGraph();

        System.out.println("\nDFS from node 0:");
        g.DFS(0);
    }
}