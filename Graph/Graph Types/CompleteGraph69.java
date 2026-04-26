import java.util.*;

class CompleteGraph {

    private int V;
    private LinkedList<Integer>[] adj;

    CompleteGraph(int v) {
        V = v;
        adj = new LinkedList[v];

        for (int i = 0; i < v; i++) {
            adj[i] = new LinkedList<>();
        }
    }

    // Create complete graph
    void buildCompleteGraph() {

        for (int i = 0; i < V; i++) {
            for (int j = i + 1; j < V; j++) {

                adj[i].add(j);
                adj[j].add(i);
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

    // Check if complete graph
    boolean isComplete() {

        for (int i = 0; i < V; i++) {

            if (adj[i].size() != V - 1)
                return false;
        }

        return true;
    }
}

public class CompleteGraph69 {
    public static void main(String[] args) {

        int n = 5;

        CompleteGraph g = new CompleteGraph(n);

        g.buildCompleteGraph();

        System.out.println("Complete Graph:");
        g.printGraph();

        if (g.isComplete()) {
            System.out.println("\nGraph is COMPLETE");
        } else {
            System.out.println("\nGraph is NOT COMPLETE");
        }
    }
}