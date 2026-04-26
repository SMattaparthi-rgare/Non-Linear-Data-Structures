class SegmentTreeLazy {
    int[] tree, lazy;
    int n;

    SegmentTreeLazy(int[] arr) {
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

    //  Apply Lazy Value
    void propagate(int node, int start, int end) {

        if (lazy[node] != 0) {

            // Apply pending update
            tree[node] += (end - start + 1) * lazy[node];

            // Pass to children
            if (start != end) {
                lazy[2 * node] += lazy[node];
                lazy[2 * node + 1] += lazy[node];
            }

            // Clear lazy
            lazy[node] = 0;
        }
    }

    // Range Update in O(log n)
    void updateRange(int node, int start, int end, int l, int r, int val) {

        // Step 1: Apply pending updates
        propagate(node, start, end);

        // Step 2: No overlap
        if (start > r || end < l)
            return;

        // Step 3: Full overlap
        if (start >= l && end <= r) {

            tree[node] += (end - start + 1) * val;

            if (start != end) {
                lazy[2 * node] += val;
                lazy[2 * node + 1] += val;
            }
            return;
        }

        // Step 4: Partial overlap
        int mid = (start + end) / 2;

        updateRange(2 * node, start, mid, l, r, val);
        updateRange(2 * node + 1, mid + 1, end, l, r, val);

        tree[node] = tree[2 * node] + tree[2 * node + 1];
    }

    // Query in O(log n)
    int query(int node, int start, int end, int l, int r) {

        // No overlap
        if (start > r || end < l)
            return 0;

        // Apply pending updates
        propagate(node, start, end);

        // Full overlap
        if (start >= l && end <= r)
            return tree[node];

        // Partial overlap
        int mid = (start + end) / 2;

        return query(2 * node, start, mid, l, r)
             + query(2 * node + 1, mid + 1, end, l, r);
    }
}

public class SegmentTreeLazyPropogationRangeUpdates26 {
    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 7};

        SegmentTreeLazy st = new SegmentTreeLazy(arr);

        System.out.println("Initial Sum (0-3): " +
            st.query(1, 0, 3, 0, 3));

        // Range Update: +2 to [1,3]
        st.updateRange(1, 0, 3, 1, 3, 2);

        System.out.println("After Update Sum (0-3): " +
            st.query(1, 0, 3, 0, 3));

        System.out.println("Sum (1-2): " +
            st.query(1, 0, 3, 1, 2));
    }
}