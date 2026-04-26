class SegmentTreeLazy {
    int[] tree, lazy;
    int n;

    SegmentTreeLazy(int[] arr) {
        n = arr.length;
        tree = new int[4 * n];
        lazy = new int[4 * n];
        build(arr, 1, 0, n - 1);
    }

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

    // Range Update
    void updateRange(int node, int start, int end, int l, int r, int val) {

        // Apply pending updates
        if (lazy[node] != 0) {
            tree[node] += (end - start + 1) * lazy[node];

            if (start != end) {
                lazy[2 * node] += lazy[node];
                lazy[2 * node + 1] += lazy[node];
            }
            lazy[node] = 0;
        }

        // No overlap
        if (start > r || end < l) return;

        // Full overlap
        if (start >= l && end <= r) {
            tree[node] += (end - start + 1) * val;

            if (start != end) {
                lazy[2 * node] += val;
                lazy[2 * node + 1] += val;
            }
            return;
        }

        int mid = (start + end) / 2;

        updateRange(2 * node, start, mid, l, r, val);
        updateRange(2 * node + 1, mid + 1, end, l, r, val);

        tree[node] = tree[2 * node] + tree[2 * node + 1];
    }

    int query(int node, int start, int end, int l, int r) {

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

        if (start >= l && end <= r)
            return tree[node];

        int mid = (start + end) / 2;

        return query(2 * node, start, mid, l, r)
             + query(2 * node + 1, mid + 1, end, l, r);
    }
}

public class SegmentTreeRangeUpdateExample23{
    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 7};

        SegmentTreeLazy st = new SegmentTreeLazy(arr);

        // Original array
        System.out.println("Array: [1, 3, 5, 7]");

        // Range Update: add +2 to index 1 to 3
        st.updateRange(1, 0, arr.length - 1, 1, 3, 2);

        System.out.println("\nUpdate: add +2 to [1, 3]");

        // Query after update
        System.out.println("Range Sum (0 to 3): " +
                st.query(1, 0, arr.length - 1, 0, 3));

        // Expected updated array
        System.out.println("New array: [1, 5, 7, 9]");
    }
}

// public class SegmentTreeRangeUpdateExample23{
//     public static void main(String[] args) {

//         int[] arr = {1, 3, 5, 7};

//         SegmentTreeLazy st = new SegmentTreeLazy(arr);

//         // Original array
//         System.out.println("Array: [1, 3, 5, 7]");

//         // Query before update
//         System.out.println("Range Sum (0 to 3): " +
//                 st.query(1, 0, arr.length - 1, 0, 3));

//         // Range Update: add 5 to index 1 to 3
//         st.updateRange(1, 0, arr.length - 1, 1, 3, 5);

//         System.out.println("Update Range (1 to 3) by +5");

//         // Query after update
//         System.out.println("Range Sum (0 to 3): " +
//                 st.query(1, 0, arr.length - 1, 0, 3));

//         // Expected new array: [1, 8, 10, 12]
//         System.out.println("New array: [1, 8, 10, 12]");
//     }
// }
