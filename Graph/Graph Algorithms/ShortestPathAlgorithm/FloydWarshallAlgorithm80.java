
class FloydWarshall {

    final static int INF = 99999;

    int V;

    FloydWarshall(int v) {
        V = v;
    }

    // Floyd-Warshall Algorithm
    void floydWarshall(int[][] graph) {

        int[][] dist = new int[V][V];

        // Step 1: Initialize distance matrix
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                dist[i][j] = graph[i][j];
            }
        }

        // Step 2: Try each node as intermediate
        for (int k = 0; k < V; k++) {

            for (int i = 0; i < V; i++) {

                for (int j = 0; j < V; j++) {

                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }

        // Step 3: Print result
        printSolution(dist);
    }

    void printSolution(int[][] dist) {

        System.out.println("All-Pairs Shortest Path Matrix:");

        for (int i = 0; i < V; i++) {

            for (int j = 0; j < V; j++) {

                if (dist[i][j] == INF)
                    System.out.print("INF ");
                else
                    System.out.print(dist[i][j] + " ");
            }

            System.out.println();
        }
    }
}

public class FloydWarshallAlgorithm80 {
    public static void main(String[] args) {

        int INF = 99999;

        int[][] graph = {
            {0,   3,   INF, 5},
            {2,   0,   INF, 4},
            {INF, 1,   0,   INF},
            {INF, INF, 2,   0}
        };

        FloydWarshall fw = new FloydWarshall(4);

        fw.floydWarshall(graph);
    }
}