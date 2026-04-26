import java.util.*;

class KosarajuSCC {

    int V;
    List<List<Integer>> adj;

    KosarajuSCC(int v) {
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

    // First DFS (fill stack by finish time)
    void dfs1(int v, boolean[] visited, Stack<Integer> stack) {

        visited[v] = true;

        for (int neighbor : adj.get(v)) {
            if (!visited[neighbor]) {
                dfs1(neighbor, visited, stack);
            }
        }

        stack.push(v);
    }

    // Reverse graph
    KosarajuSCC getTranspose() {

        KosarajuSCC gT = new KosarajuSCC(V);

        for (int i = 0; i < V; i++) {
            for (int neighbor : adj.get(i)) {
                gT.adj.get(neighbor).add(i);
            }
        }

        return gT;
    }

    // Second DFS (collect SCC)
    void dfs2(int v, boolean[] visited) {

        visited[v] = true;
        System.out.print(v + " ");

        for (int neighbor : adj.get(v)) {
            if (!visited[neighbor]) {
                dfs2(neighbor, visited);
            }
        }
    }

    // Main SCC function
    void printSCCs() {

        Stack<Integer> stack = new Stack<>();
        boolean[] visited = new boolean[V];

        // Step 1: Fill stack
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                dfs1(i, visited, stack);
            }
        }

        // Step 2: Reverse graph
        KosarajuSCC gr = getTranspose();

        Arrays.fill(visited, false);

        System.out.println("Strongly Connected Components:");

        // Step 3: Process stack
        while (!stack.isEmpty()) {

            int v = stack.pop();

            if (!visited[v]) {
                gr.dfs2(v, visited);
                System.out.println();
            }
        }
    }
}

public class KosarajuSCC83 {
    public static void main(String[] args) {

        KosarajuSCC g = new KosarajuSCC(5);

        // Directed graph
        g.addEdge(1, 0);
        g.addEdge(0, 2);
        g.addEdge(2, 1);
        g.addEdge(0, 3);
        g.addEdge(3, 4);

        g.printSCCs();
    }
}