class SegmentTreeXOR {
    int[] tree;
    int n;

    SegmentTreeXOR(int[] arr) {
        n = arr.length;
        tree = new int[4 * n];
        build(arr, 1, 0, n - 1);
    }

    void build(int[] arr, int node, int start, int end) {
        if (start == end) {
            tree[node] = arr[start];
        } else {
            int mid = (start + end) / 2;

         //   build(2 * node, start, mid, arr);
          //  build(2 * node + 1, mid + 1, end, arr);

          build(arr, 2 * node, start, mid);
          build(arr, 2 * node + 1, mid + 1, end);

            tree[node] = tree[2 * node] ^ tree[2 * node + 1];
        }
    }

    int query(int node, int start, int end, int l, int r) {

        if (r < start || end < l)
            return 0;

        if (l <= start && end <= r)
            return tree[node];

        int mid = (start + end) / 2;

        return query(2 * node, start, mid, l, r)
             ^ query(2 * node + 1, mid + 1, end, l, r);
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

            tree[node] = tree[2 * node] ^ tree[2 * node + 1];
        }
    }
}

class SegmentTreeAND {
    int[] tree;
    int n;

    SegmentTreeAND(int[] arr) {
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

            tree[node] = tree[2 * node] & tree[2 * node + 1];
        }
    }

    int query(int node, int start, int end, int l, int r) {

        if (r < start || end < l)
            return Integer.MAX_VALUE;

        if (l <= start && end <= r)
            return tree[node];

        int mid = (start + end) / 2;

        return query(2 * node, start, mid, l, r)
             & query(2 * node + 1, mid + 1, end, l, r);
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

            tree[node] = tree[2 * node] & tree[2 * node + 1];
        }
    }
}

class SegmentTreeOR {
    int[] tree;
    int n;

    SegmentTreeOR(int[] arr) {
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

            tree[node] = tree[2 * node] | tree[2 * node + 1];
        }
    }

    int query(int node, int start, int end, int l, int r) {

        if (r < start || end < l)
            return 0;

        if (l <= start && end <= r)
            return tree[node];

        int mid = (start + end) / 2;

        return query(2 * node, start, mid, l, r)
             | query(2 * node + 1, mid + 1, end, l, r);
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

            tree[node] = tree[2 * node] | tree[2 * node + 1];
        }
    }
}

public class SegmentTreeBitwiseExample21 {
    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 7};

        SegmentTreeXOR xorTree = new SegmentTreeXOR(arr);
        SegmentTreeAND andTree = new SegmentTreeAND(arr);
        SegmentTreeOR orTree = new SegmentTreeOR(arr);

        System.out.println("XOR (0-3): " +
            xorTree.query(1, 0, arr.length - 1, 0, 3));

        System.out.println("AND (0-3): " +
            andTree.query(1, 0, arr.length - 1, 0, 3));

        System.out.println("OR (0-3): " +
            orTree.query(1, 0, arr.length - 1, 0, 3));
    }
}