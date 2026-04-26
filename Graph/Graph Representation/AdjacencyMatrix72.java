class AdjacencyMatrixGraph {

    private int V;
    private int[][] matrix;

    // Constructor
    AdjacencyMatrixGraph(int v) {
        V = v;
        matrix = new int[V][V];
    }

    // Add undirected edge
    void addEdge(int u, int v) {
        matrix[u][v] = 1;
        matrix[v][u] = 1; // remove for directed graph
    }

    // Add weighted edge (optional version)
    void addWeightedEdge(int u, int v, int weight) {
        matrix[u][v] = weight;
        matrix[v][u] = weight;
    }

    // Print matrix
    void printMatrix() {

        System.out.print("    ");
        for (int i = 0; i < V; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.println("   -----------");

        for (int i = 0; i < V; i++) {
            System.out.print(i + " | ");

            for (int j = 0; j < V; j++) {
                System.out.print(matrix[i][j] + " ");
            }

            System.out.println();
        }
    }

    // Check edge
    boolean hasEdge(int u, int v) {
        return matrix[u][v] == 1;
    }
}

public class AdjacencyMatrix72 {
    public static void main(String[] args) {

        AdjacencyMatrixGraph g = new AdjacencyMatrixGraph(4);

        // Add edges
        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 2);
        g.addEdge(2, 3);

        System.out.println("Adjacency Matrix:");
        g.printMatrix();

        System.out.println("\nEdge 1-3 exists? " + g.hasEdge(1, 3));
        System.out.println("Edge 2-3 exists? " + g.hasEdge(2, 3));
    }
}
