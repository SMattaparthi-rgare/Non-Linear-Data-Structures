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

    //  Precompute logs
    void buildLog() {
        log[1] = 0;

        for (int i = 2; i <= n; i++) {
            log[i] = log[i / 2] + 1;
        }
    }

    //  Build Sparse Table (STATIC preprocessing)
    void build(int[] arr) {

        for (int i = 0; i < n; i++) {
            st[i][0] = arr[i];
        }

        for (int j = 1; (1 << j) <= n; j++) {
            for (int i = 0; i + (1 << j) <= n; i++) {

                st[i][j] = Math.min(
                    st[i][j - 1],
                    st[i + (1 << (j - 1))][j - 1]
                );
            }
        }
    }

    //  Query operation (valid even after build)
    int query(int l, int r) {

        int j = log[r - l + 1];

        return Math.min(
            st[l][j],
            st[r - (1 << j) + 1][j]
        );
    }

    //  Update NOT supported
    void update(int index, int value) {
        System.out.println("Update not allowed in Sparse Table (STATIC structure)");
    }
}

public class SparseTableStaticProperty47 {
    public static void main(String[] args) {

        int[] arr = {7, 2, 5, 3, 1, 6};

        SparseTable4 st = new SparseTable4(arr);

        System.out.println("RMQ (0-3): " +
            st.query(0, 3));

        System.out.println("RMQ (2-5): " +
            st.query(2, 5));

        // Attempt update
        st.update(2, 10);
    }
}