class UnionFind {

    int[] parent, rank;

    UnionFind(int n) {

        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++)
            parent[i] = i;
    }

    // 🔥 Find with path compression
    int find(int x) {

        if (parent[x] != x)
            parent[x] = find(parent[x]);

        return parent[x];
    }

    // 🔥 Union by rank
    void union(int x, int y) {

        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY)
            return;

        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;

        } else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;

        } else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }
    }
}

class CycleDetectionUnionFind {

    int V;
    int[][] edges;

    CycleDetectionUnionFind(int v, int[][] e) {
        V = v;
        edges = e;
    }

    // 🔥 Cycle detection function
    boolean hasCycle() {

        UnionFind uf = new UnionFind(V);

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            int rootU = uf.find(u);
            int rootV = uf.find(v);

            // If same parent → cycle detected
            if (rootU == rootV)
                return true;

            uf.union(rootU, rootV);
        }

        return false;
    }
}

public class UnionFindBased86 {

    public static void main(String[] args) {

        // 🔥 Undirected graph edges
        int[][] edges = {
            {0, 1},
            {1, 2},
            {2, 3},
            {3, 0} // cycle here
        };

        CycleDetectionUnionFind graph =
                new CycleDetectionUnionFind(4, edges);

        if (graph.hasCycle()) {
            System.out.println("Graph contains a CYCLE");
        } else {
            System.out.println("Graph does NOT contain a cycle");
        }
    }
}
