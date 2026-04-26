class SparseTable6 {

    int[][] st;
    int[] log;
    int n;

    SparseTable6(int[] arr) {
        n = arr.length;
        st = new int[n][20];
        log = new int[n + 1];

        buildLog();
        build(arr);
    }

    // O(n) log preprocessing
    void buildLog() {

        log[1] = 0;

        for (int i = 2; i <= n; i++) {
            log[i] = log[i / 2] + 1;
        }
    }

    // O(n log n) preprocessing
    void build(int[] arr) {

        // Level 0: length 1 intervals
        for (int i = 0; i < n; i++) {
            st[i][0] = arr[i];
        }

        // Build higher levels
        for (int j = 1; (1 << j) <= n; j++) {

            for (int i = 0; i + (1 << j) <= n; i++) {

                st[i][j] = Math.min(
                    st[i][j - 1],
                    st[i + (1 << (j - 1))][j - 1]
                );
            }
        }
    }

    //  O(1) query
    int query(int l, int r) {

        int j = log[r - l + 1];

        return Math.min(
            st[l][j],
            st[r - (1 << j) + 1][j]
        );
    }
}

public class SparseTableProperitiesPreprocessing49 {
    public static void main(String[] args) {

        int[] arr = {6, 2, 8, 3, 1, 7};

        SparseTable6 st = new SparseTable6(arr);

        System.out.println("RMQ (1-4): " +
            st.query(1, 4));

        System.out.println("RMQ (0-5): " +
            st.query(0, 5));

        System.out.println("RMQ (2-3): " +
            st.query(2, 3));
    }
}