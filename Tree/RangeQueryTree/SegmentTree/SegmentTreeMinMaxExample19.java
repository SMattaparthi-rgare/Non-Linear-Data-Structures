class SegmentTreeMin {
    int[] tree;
    int n;

    SegmentTreeMin(int[] arr) {
        n = arr.length;
        tree = new int[4 * n];
        build(arr, 1, 0, n - 1);
    }

    // Build Tree
    void build(int[] arr, int node, int start, int end) {
        if (start == end) {
            tree[node] = arr[start];
        } else {
            int mid = (start + end) / 2;

            build(arr, 2 * node, start, mid);
            build(arr, 2 * node + 1, mid + 1, end);

            tree[node] = Math.min(tree[2 * node], tree[2 * node + 1]);
        }
    }

    // Query Min
    int query(int node, int start, int end, int l, int r) {

        // No overlap
        if (r < start || end < l)
            return Integer.MAX_VALUE;

        // Full overlap
        if (l <= start && end <= r)
            return tree[node];

        int mid = (start + end) / 2;

        int leftMin = query(2 * node, start, mid, l, r);
        int rightMin = query(2 * node + 1, mid + 1, end, l, r);

        return Math.min(leftMin, rightMin);
    }

    // Update value
    void update(int node, int start, int end, int idx, int val) {
        if (start == end) {
            tree[node] = val;
        } else {
            int mid = (start + end) / 2;

            if (idx <= mid)
                update(2 * node, start, mid, idx, val);
            else
                update(2 * node + 1, mid + 1, end, idx, val);

            tree[node] = Math.min(tree[2 * node], tree[2 * node + 1]);
        }
    }
}

class SegmentTreeMax {
    int[] tree;
    int n;

    SegmentTreeMax(int[] arr) {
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

            tree[node] = Math.max(tree[2 * node], tree[2 * node + 1]);
        }
    }

    int query(int node, int start, int end, int l, int r) {

        // No overlap
        if (r < start || end < l)
            return Integer.MIN_VALUE;

        // Full overlap
        if (l <= start && end <= r)
            return tree[node];

        int mid = (start + end) / 2;

        int leftMax = query(2 * node, start, mid, l, r);
        int rightMax = query(2 * node + 1, mid + 1, end, l, r);

        return Math.max(leftMax, rightMax);
    }

    void update(int node, int start, int end, int idx, int val) {
        if (start == end) {
            tree[node] = val;
        } else {
            int mid = (start + end) / 2;

            if (idx <= mid)
                update(2 * node, start, mid, idx, val);
            else
                update(2 * node + 1, mid + 1, end, idx, val);

            tree[node] = Math.max(tree[2 * node], tree[2 * node + 1]);
        }
    }
}

public class SegmentTreeMinMaxExample19 {
    public static void main(String[] args) {

        int[] arr = {2, 6, 1, 4, 9, 3};

        SegmentTreeMin minTree = new SegmentTreeMin(arr);
        SegmentTreeMax maxTree = new SegmentTreeMax(arr);

        System.out.println("Min (1 to 4): " +
            minTree.query(1, 0, arr.length - 1, 1, 4));

        System.out.println("Max (1 to 4): " +
            maxTree.query(1, 0, arr.length - 1, 1, 4));

        // Update index 2 → value 8
        minTree.update(1, 0, arr.length - 1, 2, 8);
        maxTree.update(1, 0, arr.length - 1, 2, 8);

        System.out.println("After Update Min (1 to 4): " +
            minTree.query(1, 0, arr.length - 1, 1, 4));

        System.out.println("After Update Max (1 to 4): " +
            maxTree.query(1, 0, arr.length - 1, 1, 4));
    }
}