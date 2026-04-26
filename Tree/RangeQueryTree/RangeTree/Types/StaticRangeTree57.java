package Tree.RangeQueryTree.RangeTree.Types;

class StaticRangeTree {

    int[] tree;

    StaticRangeTree(int[] arr) {
        tree = new int[4 * arr.length];
        build(arr, 0, 0, arr.length - 1);
    }

    // Build (STATIC)
    void build(int[] arr, int node, int l, int r) {

        if (l == r) {
            tree[node] = arr[l];
            return;
        }

        int mid = (l + r) / 2;

        build(arr, 2 * node + 1, l, mid);
        build(arr, 2 * node + 2, mid + 1, r);

        tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
    }

    // Query
    int query(int node, int l, int r, int ql, int qr) {

        if (qr < l || ql > r) return 0;

        if (ql <= l && r <= qr) return tree[node];

        int mid = (l + r) / 2;

        return query(2 * node + 1, l, mid, ql, qr)
             + query(2 * node + 2, mid + 1, r, ql, qr);
    }
}

public class StaticRangeTree57 {
    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8, 10};

        StaticRangeTree tree = new StaticRangeTree(arr);

        System.out.println("Sum (1-3): " +
            tree.query(0, 0, arr.length - 1, 1, 3));
    }
}