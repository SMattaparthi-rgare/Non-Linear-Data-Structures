
class SegmentTreePoint {
    int[] tree;
    int n;

    SegmentTreePoint(int[] arr) {
        n = arr.length;
        tree = new int[4 * n];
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

    int query(int node, int start, int end, int l, int r) {
        if (r < start || end < l) return 0;

        if (l <= start && end <= r)
            return tree[node];

        int mid = (start + end) / 2;
        return query(2 * node, start, mid, l, r)
             + query(2 * node + 1, mid + 1, end, l, r);
    }
}
/*
public class SegmentTreePointUpdatesExample22 {
    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8, 10};

        SegmentTreePoint st = new SegmentTreePoint(arr);

        // Query before update
        System.out.println("Range Sum (1 to 3): " +
                st.query(1, 0, arr.length - 1, 1, 3));

        // Point Update
        st.update(1, 0, arr.length - 1, 2, 20);

        // Query after update
        System.out.println("After Update:");
        System.out.println("Range Sum (1 to 3): " +
                st.query(1, 0, arr.length - 1, 1, 3));
    }
} */

    public class SegmentTreePointUpdatesExample22 {
    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 7};

        SegmentTreePoint st = new SegmentTreePoint(arr);

        // Original array
        System.out.println("Array: [1, 3, 5, 7]");

        // Point Update → index 1 becomes 10
        st.update(1, 0, arr.length - 1, 1, 10);

        // Updated array display
        System.out.println("Update index 1 -> 10");
        System.out.println("New array: [1, 10, 5, 7]");
    }
}