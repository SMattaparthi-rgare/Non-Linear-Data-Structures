class Fenwick2D {

    int[][] bit;
    int n, m;

    Fenwick2D(int n, int m) {
        this.n = n;
        this.m = m;
        bit = new int[n + 1][m + 1];
    }

    // 🔥 Update cell (x, y)
    void update(int x, int y, int val) {

        for (int i = x; i <= n; i += (i & -i)) {
            for (int j = y; j <= m; j += (j & -j)) {
                bit[i][j] += val;
            }
        }
    }

    // 🔥 Prefix sum (1,1 → x,y)
    int query(int x, int y) {

        int sum = 0;

        for (int i = x; i > 0; i -= (i & -i)) {
            for (int j = y; j > 0; j -= (j & -j)) {
                sum += bit[i][j];
            }
        }

        return sum;
    }

    // 🔥 Rectangle sum
    int rangeQuery(int x1, int y1, int x2, int y2) {

        return query(x2, y2)
             - query(x1 - 1, y2)
             - query(x2, y1 - 1)
             + query(x1 - 1, y1 - 1);
    }
}

public class FenwickTree2DVariants42 {
    public static void main(String[] args) {

        Fenwick2D ft = new Fenwick2D(4, 4);

        // Build matrix values
        int[][] matrix = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
        };

        // 🔥 Build BIT
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                ft.update(i + 1, j + 1, matrix[i][j]);
            }
        }

        System.out.println("Sum (1,1)-(2,2): " +
            ft.rangeQuery(1, 1, 2, 2));

        System.out.println("Sum (2,2)-(4,4): " +
            ft.rangeQuery(2, 2, 4, 4));

        // 🔥 Update value
        ft.update(2, 2, 5);

        System.out.println("After update (1,1)-(2,2): " +
            ft.rangeQuery(1, 1, 2, 2));
    }
}
