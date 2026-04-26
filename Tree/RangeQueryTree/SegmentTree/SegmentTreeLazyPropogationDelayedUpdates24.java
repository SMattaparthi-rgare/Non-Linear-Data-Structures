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

    // Range Update (add val to [l, r])
    void updateRange(int node, int start, int end, int l, int r, int val) {

        // STEP 1: Apply pending lazy updates
        if (lazy[node] != 0) {
            tree[node] += (end - start + 1) * lazy[node];

            if (start != end) {
                lazy[2 * node] += lazy[node];
                lazy[2 * node + 1] += lazy[node];
            }
            lazy[node] = 0;
        }

        // STEP 2: No overlap
        if (start > r || end < l) return;

        // STEP 3: Full overlap
        if (start >= l && end <= r) {
            tree[node] += (end - start + 1) * val;

            if (start != end) {
                lazy[2 * node] += val;
                lazy[2 * node + 1] += val;
            }
            return;
        }

        // STEP 4: Partial overlap
        int mid = (start + end) / 2;
        updateRange(2 * node, start, mid, l, r, val);
        updateRange(2 * node + 1, mid + 1, end, l, r, val);

        tree[node] = tree[2 * node] + tree[2 * node + 1];
    }

    // Query range sum
    int query(int node, int start, int end, int l, int r) {

        // No overlap
        if (start > r || end < l)
            return 0;

        // Apply pending updates
        if (lazy[node] != 0) {
            tree[node] += (end - start + 1) * lazy[node];

            if (start != end) {
                lazy[2 * node] += lazy[node];
                lazy[2 * node + 1] += lazy[node];
            }
            lazy[node] = 0;
        }

        // Full overlap
        if (start >= l && end <= r)
            return tree[node];

        // Partial overlap
        int mid = (start + end) / 2;
        return query(2 * node, start, mid, l, r)
             + query(2 * node + 1, mid + 1, end, l, r);
    }
}

public class SegmentTreeLazyPropogationDelayedUpdates24 {
    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 7};

        LazySegmentTree st = new LazySegmentTree(arr);

        // Initial query
        System.out.println("Sum (0-3): " +
            st.query(1, 0, 3, 0, 3));

        // Range update: +2 to [1,3]
        st.updateRange(1, 0, 3, 1, 3, 2);

        // After update
        System.out.println("After Update Sum (0-3): " +
            st.query(1, 0, 3, 0, 3));

        System.out.println("Sum (1-2): " +
            st.query(1, 0, 3, 1, 2));
    }
}