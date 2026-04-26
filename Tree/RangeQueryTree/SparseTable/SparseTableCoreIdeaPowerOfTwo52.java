class SparseTable4 {

    int[][] st;
    int[] log;
    int n;

    SparseTable4(int[] arr) {
        n = arr.length;

        st = new int[n][20];
        log = new int[n + 1];

        buildLog();
        build(arr);
    }

    // Precompute logs
    void buildLog() {

        log[1] = 0;

        for (int i = 2; i <= n; i++) {
            log[i] = log[i / 2] + 1;
        }
    }

    // Core Idea: Precompute power-of-2 intervals
    void build(int[] arr) {

        // j = 0 → length 1
        for (int i = 0; i < n; i++) {
            st[i][0] = arr[i];
        }

        // j = 1..log n → power of 2 ranges
        for (int j = 1; (1 << j) <= n; j++) {

            for (int i = 0; i + (1 << j) <= n; i++) {

                st[i][j] = Math.min(
                    st[i][j - 1],
                    st[i + (1 << (j - 1))][j - 1]
                );
            }
        }
    }

    // Query using power-of-2 decomposition
    int query(int l, int r) {

        int j = log[r - l + 1];

        return Math.min(
            st[l][j],
            st[r - (1 << j) + 1][j]
        );
    }
}

public class SparseTableCoreIdeaPowerOfTwo52 {
    public static void main(String[] args) {

        int[] arr = {7, 2, 5, 3, 1, 6};

        SparseTable4 st = new SparseTable4(arr);

        System.out.println("RMQ (1-4): " +
            st.query(1, 4));

        System.out.println("RMQ (0-5): " +
            st.query(0, 5));

        System.out.println("RMQ (2-3): " +
            st.query(2, 3));
    }
}