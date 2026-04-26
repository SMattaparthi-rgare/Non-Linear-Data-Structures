import java.util.*;

class BipartiteGraph {

    private int V;
    private LinkedList<Integer>[] adj;

    BipartiteGraph(int v) {
        V = v;
        adj = new LinkedList[v];

        for (int i = 0; i < v; i++) {
            adj[i] = new LinkedList<>();
        }
    }

    //  Add edge
    void addEdge(int u, int v) {
        adj[u].add(v);
        adj[v].add(u);
    }

    //  BFS check bipartite
    boolean isBipartite() {

        int[] color = new int[V];
        Arrays.fill(color, -1);

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < V; i++) {

            if (color[i] == -1) {

                color[i] = 0;
                q.add(i);

                while (!q.isEmpty()) {

                    int node = q.poll();

                    for (int neighbor : adj[node]) {

                        if (color[neighbor] == -1) {
                            color[neighbor] = 1 - color[node];
                            q.add(neighbor);
                        } else if (color[neighbor] == color[node]) {
                            return false; // conflict
                        }
                    }
                }
            }
        }

        return true;
    }

    //  Print graph
    void printGraph() {

        for (int i = 0; i < V; i++) {
            System.out.print(i + "=");
            for (int node : adj[i]) {
                System.out.print(node + " ");
            }
            System.out.println();
        }
    }
}

public class BipartiteGraph70 {
    public static void main(String[] args) {

        BipartiteGraph g = new BipartiteGraph(4);

        //  Bipartite graph example
        g.addEdge(0, 1);
        g.addEdge(0, 3);
        g.addEdge(2, 1);
        g.addEdge(2, 3);

        System.out.println("Graph:");
        g.printGraph();

        if (g.isBipartite()) {
            System.out.println("\nGraph is BIPARTITE");
        } else {
            System.out.println("\nGraph is NOT BIPARTITE");
        }
    }
}