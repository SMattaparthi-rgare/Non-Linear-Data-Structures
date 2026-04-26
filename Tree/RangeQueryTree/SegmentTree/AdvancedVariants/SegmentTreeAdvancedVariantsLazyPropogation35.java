class LazySegmentTree {

    int[] tree, lazy;
    int n;

    LazySegmentTree(int[] arr) {
        n = arr.length;
        tree = new int[4 * n];
        lazy = new int[4 * n];
        build(arr, 1, 0, n - 1);
    }

    // Build tree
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

    // 🔥 Apply pending updates
    void propagate(int node, int start, int end) {

        if (lazy[node] != 0) {

            // Apply pending value
            tree[node] += (end - start + 1) * lazy[node];

            // Push to children
            if (start != end) {
                lazy[2 * node] += lazy[node];
                lazy[2 * node + 1] += lazy[node];
            }

            // Clear lazy
            lazy[node] = 0;
        }
    }

    //  Range Update
    void updateRange(int node, int start, int end,
                     int l, int r, int val) {

        propagate(node, start, end);

        // No overlap
        if (start > r || end < l)
            return;

        // Full overlap
        if (start >= l && end <= r) {
            tree[node] += (end - start + 1) * val;

            if (start != end) {
                lazy[2 * node] += val;
                lazy[2 * node + 1] += val;
            }
            return;
        }

        // Partial overlap
        int mid = (start + end) / 2;

        updateRange(2 * node, start, mid, l, r, val);
        updateRange(2 * node + 1, mid + 1, end, l, r, val);

        tree[node] = tree[2 * node] + tree[2 * node + 1];
    }

    // 🔥 Range Query
    int query(int node, int start, int end,
              int l, int r) {

        propagate(node, start, end);

        // No overlap
        if (start > r || end < l)
            return 0;

        // Full overlap
        if (start >= l && end <= r)
            return tree[node];

        // Partial overlap
        int mid = (start + end) / 2;

        return query(2 * node, start, mid, l, r) +
               query(2 * node + 1, mid + 1, end, l, r);
    }
}

public class SegmentTreeAdvancedVariantsLazyPropogation35 {
    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 7, 9};

        LazySegmentTree st = new LazySegmentTree(arr);

        // Initial query
        System.out.println("Sum (0-4): " +
            st.query(1, 0, 4, 0, 4));

        // Range update: add +2 to [1,3]
        st.updateRange(1, 0, 4, 1, 3, 2);

        // After update
        System.out.println("Sum (0-4): " +
            st.query(1, 0, 4, 0, 4));

        System.out.println("Sum (1-3): " +
            st.query(1, 0, 4, 1, 3));
    }
}