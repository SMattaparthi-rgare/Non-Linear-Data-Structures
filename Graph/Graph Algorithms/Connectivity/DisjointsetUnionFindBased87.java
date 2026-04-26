class DisjointSet {

    int[] parent, rank;

    DisjointSet(int n) {

        parent = new int[n];
        rank = new int[n];

        // Each node is its own parent initially
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
    }

    // Find with Path Compression
    int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]); // compression
        }

        return parent[x];
    }

    // Union by Rank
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

    // Check connectivity
    boolean connected(int x, int y) {
        return find(x) == find(y);
    }

    // Print parent array (debug)
    void printSets() {

        System.out.print("Parent Array: ");

        for (int i = 0; i < parent.length; i++) {
            System.out.print(parent[i] + " ");
        }

        System.out.println();
    }
}

public class DisjointsetUnionFindBased87 {

    public static void main(String[] args) {

        DisjointSet ds = new DisjointSet(7);

        // Create connections
        ds.union(0, 1);
        ds.union(1, 2);
        ds.union(3, 4);
        ds.union(5, 6);
        ds.union(4, 5);

        ds.printSets();

        // Connectivity checks
        System.out.println("0 connected to 2 ? " + ds.connected(0, 2));
        System.out.println("0 connected to 3 ? " + ds.connected(0, 3));
        System.out.println("4 connected to 6 ? " + ds.connected(4, 6));
    }
}