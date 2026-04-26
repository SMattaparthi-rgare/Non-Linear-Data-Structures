import java.util.*;

class Edge {
    int src, dest, weight;

    Edge(int s, int d, int w) {
        src = s;
        dest = d;
        weight = w;
    }
}

class DSU {

    int[] parent, rank;

    DSU(int n) {
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++)
            parent[i] = i;
    }

    int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);
        return parent[x];
    }

    void union(int x, int y) {

        int rootX = find(x);
        int rootY = find(y);

        if (rootX != rootY) {

            if (rank[rootX] < rank[rootY])
                parent[rootX] = rootY;
            else if (rank[rootX] > rank[rootY])
                parent[rootY] = rootX;
            else {
                parent[rootY] = rootX;
                rank[rootX]++;
            }
        }
    }
}

class KruskalMST {

    int V;
    List<Edge> edges = new ArrayList<>();

    KruskalMST(int v) {
        V = v;
    }

    void addEdge(int u, int v, int w) {
        edges.add(new Edge(u, v, w));
    }

    void findMST() {

        // Step 1: Sort edges by weight
        edges.sort(Comparator.comparingInt(e -> e.weight));

        DSU dsu = new DSU(V);

        int totalCost = 0;

        System.out.println("Edges in MST:");

        for (Edge e : edges) {

            int root1 = dsu.find(e.src);
            int root2 = dsu.find(e.dest);

            if (root1 != root2) {

                System.out.println(e.src + " - " + e.dest + " : " + e.weight);

                totalCost += e.weight;
                dsu.union(root1, root2);
            }
        }

        System.out.println("Total MST Cost: " + totalCost);
    }
}


public class KruskalAlgorithm76 {
    public static void main(String[] args) {

        KruskalMST graph = new KruskalMST(4);

        // 🔥 Add edges (u, v, weight)
        graph.addEdge(0, 1, 10);
        graph.addEdge(0, 2, 6);
        graph.addEdge(0, 3, 5);
        graph.addEdge(1, 3, 15);
        graph.addEdge(2, 3, 4);

        graph.findMST();
    }
}