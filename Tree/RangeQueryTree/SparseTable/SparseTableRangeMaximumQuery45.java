class SparseTableMax {

    int[][] st;
    int[] log;
    int n;

    SparseTableMax(int[] arr) {
        n = arr.length;
        st = new int[n][20];
        log = new int[n + 1];

        buildLog();
        build(arr);
    }

    // 🔥 Precompute logs
    void buildLog() {
        log[1] = 0;

        for (int i = 2; i <= n; i++) {
            log[i] = log[i / 2] + 1;
        }
    }

    // 🔥 Build Sparse Table for MAX
    void build(int[] arr) {

        for (int i = 0; i < n; i++) {
            st[i][0] = arr[i];
        }

        for (int j = 1; (1 << j) <= n; j++) {
            for (int i = 0; i + (1 << j) <= n; i++) {

                st[i][j] = Math.max(
                    st[i][j - 1],
                    st[i + (1 << (j - 1))][j - 1]
                );
            }
        }
    }

    // 🔥 Range Maximum Query
    int query(int l, int r) {

        int j = log[r - l + 1];

        return Math.max(
            st[l][j],
            st[r - (1 << j) + 1][j]
        );
    }
}

public class SparseTableRangeMaximumQuery45 {
    public static void main(String[] args) {

        int[] arr = {2, 5, 1, 4, 9, 3, 6, 8};

        SparseTableMax st = new SparseTableMax(arr);

        System.out.println("Max (1-4): " +
            st.query(1, 4));

        System.out.println("Max (0-3): " +
            st.query(0, 3));

        System.out.println("Max (2-7): " +
            st.query(2, 7));
    }
}
