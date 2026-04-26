class SparseTable2D {

    int[][][][] st;
    int[] logRow, logCol;
    int n, m;

    SparseTable2D(int[][] arr) {
        n = arr.length;
        m = arr[0].length;

        st = new int[n][m][10][10];
        logRow = new int[n + 1];
        logCol = new int[m + 1];

        buildLogs();
        build(arr);
    }

    // Precompute logs
    void buildLogs() {

        for (int i = 2; i <= n; i++)
            logRow[i] = logRow[i / 2] + 1;

        for (int i = 2; i <= m; i++)
            logCol[i] = logCol[i / 2] + 1;
    }

    // Build 2D Sparse Table
    void build(int[][] arr) {

        // Base case
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                st[i][j][0][0] = arr[i][j];

        // Build columns
        for (int k = 1; (1 << k) <= m; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j + (1 << k) <= m; j++) {

                    st[i][j][0][k] = Math.min(
                        st[i][j][0][k - 1],
                        st[i][j + (1 << (k - 1))][0][k - 1]
                    );
                }
            }
        }

        // Build rows
        for (int k = 1; (1 << k) <= n; k++) {
            for (int i = 0; i + (1 << k) <= n; i++) {
                for (int j = 0; j < m; j++) {

                    st[i][j][k][0] = Math.min(
                        st[i][j][k - 1][0],
                        st[i + (1 << (k - 1))][j][k - 1][0]
                    );
                }
            }
        }

        // Combine 2D
        for (int i = 1; (1 << i) <= n; i++) {
            for (int j = 1; (1 << j) <= m; j++) {

                for (int x = 0; x + (1 << i) <= n; x++) {
                    for (int y = 0; y + (1 << j) <= m; y++) {

                        st[x][y][i][j] = Math.min(
                            Math.min(
                                st[x][y][i - 1][j - 1],
                                st[x + (1 << (i - 1))][y][i - 1][j - 1]
                            ),
                            Math.min(
                                st[x][y + (1 << (j - 1))][i - 1][j - 1],
                                st[x + (1 << (i - 1))][y + (1 << (j - 1))][i - 1][j - 1]
                            )
                        );
                    }
                }
            }
        }
    }

    // Query
    int query(int x1, int y1, int x2, int y2) {

        int kx = logRow[x2 - x1 + 1];
        int ky = logCol[y2 - y1 + 1];

        int a = st[x1][y1][kx][ky];
        int b = st[x2 - (1 << kx) + 1][y1][kx][ky];
        int c = st[x1][y2 - (1 << ky) + 1][kx][ky];
        int d = st[x2 - (1 << kx) + 1][y2 - (1 << ky) + 1][kx][ky];

        return Math.min(Math.min(a, b), Math.min(c, d));
    }
}

public class SparseTableVariants2DSparseTable50 {
    public static void main(String[] args) {

        int[][] arr = {
            {1, 3, 2},
            {4, 6, 5},
            {7, 8, 9}
        };

        SparseTable2D st = new SparseTable2D(arr);

        System.out.println("Min (0,0)-(2,2): " +
            st.query(0, 0, 2, 2));

        System.out.println("Min (0,1)-(2,2): " +
            st.query(0, 1, 2, 2));
    }
}