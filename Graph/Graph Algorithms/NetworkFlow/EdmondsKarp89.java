import java.util.*;

class EdmondsKarp {

    int V;

    EdmondsKarp(int v) {
        V = v;
    }

    // BFS to find shortest augmenting path
    boolean bfs(int[][] residual, int s, int t, int[] parent) {

        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();

        queue.add(s);
        visited[s] = true;
        parent[s] = -1;

        while (!queue.isEmpty()) {

            int u = queue.poll();

            for (int v = 0; v < V; v++) {

                if (!visited[v] && residual[u][v] > 0) {

                    queue.add(v);
                    parent[v] = u;
                    visited[v] = true;

                    if (v == t)
                        return true;
                }
            }
        }

        return false;
    }

    // Max Flow computation
    int maxFlow(int[][] graph, int s, int t) {

        int[][] residual = new int[V][V];

        // Copy graph
        for (int i = 0; i < V; i++)
            for (int j = 0; j < V; j++)
                residual[i][j] = graph[i][j];

        int[] parent = new int[V];
        int maxFlow = 0;

        // While path exists
        while (bfs(residual, s, t, parent)) {

            // Find bottleneck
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

public class EdmondsKarp89 {

    public static void main(String[] args) {

        int V = 4;

        int[][] graph = {
            {0, 10, 10, 0},
            {0, 0, 2, 4},
            {0, 0, 0, 8},
            {0, 0, 0, 0}
        };

        EdmondsKarp ek = new EdmondsKarp(V);

        int maxFlow = ek.maxFlow(graph, 0, 3);

        System.out.println("Maximum Flow: " + maxFlow);
    }
}