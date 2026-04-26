class StaticSegmentTree {
    int[] tree;
    int n;

    StaticSegmentTree(int[] arr) {
        n = arr.length;
        tree = new int[4 * n]; // fixed size
        build(arr, 1, 0, n - 1);
    }

    // Build once
    void build(int[] arr, int node, int start, int end) {
        if (start == end) {
            tree[node] = arr[start];
        } else {
            int mid = (start + end) / 2;

            build(arr, 2 * node, start, mid);
            build(arr, 2 * node + 1, mid + 1, end);

            tree[node] = tree[2 * node] + tree[2 * node + 1];
        }
    }

    // Query
    int query(int node, int start, int end, int l, int r) {

        if (r < start || end < l)
            return 0;

        if (l <= start && end <= r)
            return tree[node];

        int mid = (start + end) / 2;

        return query(2 * node, start, mid, l, r)
             + query(2 * node + 1, mid + 1, end, l, r);
    }

    // Point Update
    void update(int node, int start, int end, int idx, int val) {

        if (start == end) {
            tree[node] = val;
        } else {
            int mid = (start + end) / 2;

            if (idx <= mid)
                update(2 * node, start, mid, idx, val);
            else
                update(2 * node + 1, mid + 1, end, idx, val);

            tree[node] = tree[2 * node] + tree[2 * node + 1];
        }
    }
}

public class SegmentTreeStructuralVariantsStatic28 {
    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8};

        StaticSegmentTree st = new StaticSegmentTree(arr);

        // Query
        System.out.println("Sum (1-3): " +
            st.query(1, 0, arr.length - 1, 1, 3));

        // Update index 2 → 10
        st.update(1, 0, arr.length - 1, 2, 10);

        System.out.println("After Update Sum (1-3): " +
            st.query(1, 0, arr.length - 1, 1, 3));
    }
}