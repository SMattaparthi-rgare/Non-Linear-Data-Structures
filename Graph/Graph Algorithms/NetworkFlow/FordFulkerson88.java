import java.util.*;

class FordFulkerson {

    int V;

    FordFulkerson(int v) {
        V = v;
    }

    // DFS to find path
    boolean dfs(int u, int t, int[] parent, int[][] residual, boolean[] visited) {

        if (u == t)
            return true;

        visited[u] = true;

        for (int v = 0; v < V; v++) {

            if (!visited[v] && residual[u][v] > 0) {

                parent[v] = u;

                if (dfs(v, t, parent, residual, visited))
                    return true;
            }
        }

        return false;
    }

    // Main Ford-Fulkerson
    int maxFlow(int[][] graph, int s, int t) {

        int[][] residual = new int[V][V];

        // Copy graph → residual
        for (int i = 0; i < V; i++)
            for (int j = 0; j < V; j++)
                residual[i][j] = graph[i][j];

        int[] parent = new int[V];
        int maxFlow = 0;

        while (true) {

            boolean[] visited = new boolean[V];
            Arrays.fill(parent, -1);

            // Find augmenting path
            if (!dfs(s, t, parent, residual, visited))
                break;

            // Find minimum capacity (bottleneck)
            int pathFlow = Integer.MAX_VALUE;

            for (int v = t; v != s; v = parent[v]) {
                int u = parent[v];
                pathFlow = Math.min(pathFlow, residual[u][v]);
            }

            // Update residual graph
            for (int v = t; v != s; v = parent[v]) {
                int u = parent[v];
                residual[u][v] -= pathFlow;
                residual[v][u] += pathFlow;
            }

            maxFlow += pathFlow;
        }

        return maxFlow;
    }
}

public class FordFulkerson88 {

    public static void main(String[] args) {

        int V = 4;

        int[][] graph = {
            {0, 10, 10, 0},
            {0, 0, 2, 4},
            {0, 0, 0, 8},
            {0, 0, 0, 0}
        };

        FordFulkerson ff = new FordFulkerson(V);

        int maxFlow = ff.maxFlow(graph, 0, 3);

        System.out.println("Maximum Flow: " + maxFlow);
    }
}
