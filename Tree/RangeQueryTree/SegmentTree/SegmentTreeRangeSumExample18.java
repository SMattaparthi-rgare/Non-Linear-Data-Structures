class SegmentTree {
    int[] tree;
    int n;

    // Constructor
    SegmentTree(int[] arr) {
        n = arr.length;
        tree = new int[4 * n]; // safe size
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

    // Query range sum
    int query(int node, int start, int end, int l, int r) {

        // No overlap
        if (r < start || end < l)
            return 0;

        // Complete overlap
        if (l <= start && end <= r)
            return tree[node];

        // Partial overlap
        int mid = (start + end) / 2;

        int leftSum = query(2 * node, start, mid, l, r);
        int rightSum = query(2 * node + 1, mid + 1, end, l, r);

        return leftSum + rightSum;
    }

    // Update single element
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

public class SegmentTreeRangeSumExample18 {

    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 7, 9, 11};

        SegmentTree st = new SegmentTree(arr);

        // Query sum from index 1 to 3
        int result = st.query(1, 0, arr.length - 1, 1, 3);
        System.out.println("Sum (1 to 3): " + result);

        // Update index 1 → value = 10
        st.update(1, 0, arr.length - 1, 1, 10);

        result = st.query(1, 0, arr.length - 1, 1, 3);
        System.out.println("After Update, Sum (1 to 3): " + result);
    }
}