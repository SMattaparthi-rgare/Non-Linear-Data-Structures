class SegmentTree {

    int[] tree;
    int n;

    SegmentTree(int[] arr) {
        n = arr.length;
        tree = new int[4 * n];
        build(arr, 1, 0, n - 1);
    }

    // 🌳 Divide and Conquer Build
    void build(int[] arr, int node, int start, int end) {

        // Base case: single element
        if (start == end) {
            tree[node] = arr[start];
            return;
        }

        int mid = (start + end) / 2;

        // 🔻 Divide
        build(arr, 2 * node, start, mid);
        build(arr, 2 * node + 1, mid + 1, end);

        // 🔺 Conquer (Merge)
        tree[node] = tree[2 * node] + tree[2 * node + 1];
    }

    // 🔍 Query (Divide + Conquer)
    int query(int node, int start, int end, int l, int r) {

        // No overlap
        if (end < l || start > r)
            return 0;

        // Complete overlap
        if (l <= start && end <= r)
            return tree[node];

        int mid = (start + end) / 2;

        // Divide + Conquer
        int left = query(2 * node, start, mid, l, r);
        int right = query(2 * node + 1, mid + 1, end, l, r);

        return left + right; // Merge
    }

    // 🔧 Point Update (still divide & conquer)
    void update(int node, int start, int end, int idx, int val) {

        if (start == end) {
            tree[node] = val;
            return;
        }

        int mid = (start + end) / 2;

        if (idx <= mid)
            update(2 * node, start, mid, idx, val);
        else
            update(2 * node + 1, mid + 1, end, idx, val);

        tree[node] = tree[2 * node] + tree[2 * node + 1];
    }
}

public class SegmentTreeDivideAndConquer36 {
    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8};

        SegmentTree st = new SegmentTree(arr);

        System.out.println("Sum (0-3): " +
            st.query(1, 0, 3, 0, 3));

        System.out.println("Sum (1-2): " +
            st.query(1, 0, 3, 1, 2));

        st.update(1, 0, 3, 2, 10);

        System.out.println("After update (0-3): " +
            st.query(1, 0, 3, 0, 3));
    }
}