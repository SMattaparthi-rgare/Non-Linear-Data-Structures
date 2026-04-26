class SegmentTree2D {

    int[][] tree;
    int n, m;

    SegmentTree2D(int[][] grid) {
        n = grid.length;
        m = grid[0].length;
        tree = new int[4 * n][4 * m];
        buildX(grid, 1, 0, n - 1);
    }

    // Build over rows
    void buildX(int[][] grid, int vx, int lx, int rx) {

        if (lx == rx) {
            buildY(grid, vx, lx, rx, 1, 0, m - 1);
        } else {
            int mx = (lx + rx) / 2;

            buildX(grid, 2 * vx, lx, mx);
            buildX(grid, 2 * vx + 1, mx + 1, rx);

            buildY(grid, vx, lx, rx, 1, 0, m - 1);
        }
    }

    // Build over columns
    void buildY(int[][] grid, int vx, int lx, int rx, int vy, int ly, int ry) {

        if (ly == ry) {
            if (lx == rx)
                tree[vx][vy] = grid[lx][ly];
            else
                tree[vx][vy] = tree[2 * vx][vy] + tree[2 * vx + 1][vy];
        } else {
            int my = (ly + ry) / 2;

            buildY(grid, vx, lx, rx, 2 * vy, ly, my);
            buildY(grid, vx, lx, rx, 2 * vy + 1, my + 1, ry);

            tree[vx][vy] = tree[vx][2 * vy] + tree[vx][2 * vy + 1];
        }
    }

    // Query helper Y
    int queryY(int vx, int vy, int ly, int ry, int ql, int qr) {

        if (qr < ly || ry < ql)
            return 0;

        if (ql <= ly && ry <= qr)
            return tree[vx][vy];

        int my = (ly + ry) / 2;

        return queryY(vx, 2 * vy, ly, my, ql, qr) +
               queryY(vx, 2 * vy + 1, my + 1, ry, ql, qr);
    }

    // Query helper X
    int queryX(int vx, int lx, int rx,
               int xl, int xr,
               int yl, int yr) {

        if (xr < lx || rx < xl)
            return 0;

        if (xl <= lx && rx <= xr)
            return queryY(vx, 1, 0, m - 1, yl, yr);

        int mx = (lx + rx) / 2;

        return queryX(2 * vx, lx, mx, xl, xr, yl, yr) +
               queryX(2 * vx + 1, mx + 1, rx, xl, xr, yl, yr);
    }

    // Public query
    int query(int x1, int y1, int x2, int y2) {
        return queryX(1, 0, n - 1, x1, x2, y1, y2);
    }
}

public class SegmentTreeAdvancedVariants2DSegmentTree34 {
    public static void main(String[] args) {

        int[][] grid = {
            {1, 2},
            {3, 4}
        };

        SegmentTree2D st = new SegmentTree2D(grid);

        System.out.println("Sum (0,0) to (1,1): " +
            st.query(0, 0, 1, 1));

        System.out.println("Sum (0,0) to (0,1): " +
            st.query(0, 0, 0, 1));
    }
}