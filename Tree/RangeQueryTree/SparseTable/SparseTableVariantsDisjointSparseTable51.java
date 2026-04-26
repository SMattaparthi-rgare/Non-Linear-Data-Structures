class DisjointSparseTable {

    int[][] table;
    int n;
    int LOG;

    DisjointSparseTable(int[] arr) {
        n = arr.length;
        LOG = 32 - Integer.numberOfLeadingZeros(n);

        table = new int[LOG][n];

        build(arr);
    }

    // Combine function (SUM here)
    int combine(int a, int b) {
        return a + b;
    }

    // Build Disjoint Sparse Table
    void build(int[] arr) {

        // Level 0 = original array
        for (int i = 0; i < n; i++) {
            table[0][i] = arr[i];
        }

        for (int k = 1; k < LOG; k++) {

            int len = 1 << k;

            for (int block = 0; block < n; block += (len << 1)) {

                int mid = Math.min(block + len, n);
                int right = Math.min(block + (len << 1), n);

                // Left part → suffix sums
                if (mid - 1 >= block) {
                    table[k][mid - 1] = arr[mid - 1];

                    for (int i = mid - 2; i >= block; i--) {
                        table[k][i] =
                            combine(arr[i], table[k][i + 1]);
                    }
                }

                // Right part → prefix sums
                if (mid < right) {
                    table[k][mid] = arr[mid];

                    for (int i = mid + 1; i < right; i++) {
                        table[k][i] =
                            combine(table[k][i - 1], arr[i]);
                    }
                }
            }
        }
    }

    // O(1) Query
    int query(int l, int r) {

        if (l == r)
            return table[0][l];

        int k = 31 - Integer.numberOfLeadingZeros(l ^ r);

        return combine(table[k][l], table[k][r]);
    }
}

public class SparseTableVariantsDisjointSparseTable51 {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6};

        DisjointSparseTable dst =
                new DisjointSparseTable(arr);

        System.out.println("Sum (1-4): " +
                dst.query(1, 4));

        System.out.println("Sum (0-5): " +
                dst.query(0, 5));

        System.out.println("Sum (2-3): " +
                dst.query(2, 3));
    }
}