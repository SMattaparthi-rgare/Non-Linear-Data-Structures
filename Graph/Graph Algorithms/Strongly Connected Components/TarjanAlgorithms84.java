import java.util.*;

class TarjanSCC {

    int V;
    List<List<Integer>> adj;

    int time = 0;

    int[] disc, low;
    boolean[] inStack;

    Stack<Integer> stack = new Stack<>();

    TarjanSCC(int v) {
        V = v;

        adj = new ArrayList<>();

        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }

        disc = new int[V];
        low = new int[V];
        inStack = new boolean[V];

        Arrays.fill(disc, -1);
        Arrays.fill(low, -1);
    }

    // Add directed edge
    void addEdge(int u, int v) {
        adj.get(u).add(v);
    }

    // DFS function
    void dfs(int u) {

        disc[u] = low[u] = time++;
        stack.push(u);
        inStack[u] = true;

        for (int v : adj.get(u)) {

            if (disc[v] == -1) {

                dfs(v);

                low[u] = Math.min(low[u], low[v]);

            } else if (inStack[v]) {

                low[u] = Math.min(low[u], disc[v]);
            }
        }

        // If u is root of SCC
        if (low[u] == disc[u]) {

            System.out.println("SCC:");

            while (true) {

                int node = stack.pop();
                inStack[node] = false;

                System.out.print(node + " ");

                if (node == u) break;
            }

            System.out.println();
        }
    }

    // Main function
    void findSCCs() {

        for (int i = 0; i < V; i++) {
            if (disc[i] == -1) {
                dfs(i);
            }
        }
    }
}

public class TarjanAlgorithms84 {
    public static void main(String[] args) {

        TarjanSCC g = new TarjanSCC(5);

        // Directed graph
        g.addEdge(1, 0);
        g.addEdge(0, 2);
        g.addEdge(2, 1);
        g.addEdge(0, 3);
        g.addEdge(3, 4);

        g.findSCCs();
    }
}