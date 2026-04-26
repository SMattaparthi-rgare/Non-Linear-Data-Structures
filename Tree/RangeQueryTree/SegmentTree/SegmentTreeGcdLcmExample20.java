class SegmentTreeGCD {
    int[] tree;
    int n;

    SegmentTreeGCD(int[] arr) {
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

            tree[node] = gcd(tree[2 * node], tree[2 * node + 1]);
        }
    }

    int query(int node, int start, int end, int l, int r) {

        // No overlap
        if (r < start || end < l)
            return 0; // identity for GCD

        // Full overlap
        if (l <= start && end <= r)
            return tree[node];

        int mid = (start + end) / 2;

        int left = query(2 * node, start, mid, l, r);
        int right = query(2 * node + 1, mid + 1, end, l, r);

        return gcd(left, right);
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

            tree[node] = gcd(tree[2 * node], tree[2 * node + 1]);
        }
    }

    static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }
}


class SegmentTreeLCM {
    int[] tree;
    int n;

    SegmentTreeLCM(int[] arr) {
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

            tree[node] = lcm(tree[2 * node], tree[2 * node + 1]);
        }
    }

    int query(int node, int start, int end, int l, int r) {

        // No overlap
        if (r < start || end < l)
            return 1; // identity for LCM

        // Full overlap
        if (l <= start && end <= r)
            return tree[node];

        int mid = (start + end) / 2;

        int left = query(2 * node, start, mid, l, r);
        int right = query(2 * node + 1, mid + 1, end, l, r);

        return lcm(left, right);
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

            tree[node] = lcm(tree[2 * node], tree[2 * node + 1]);
        }
    }

    static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    static int lcm(int a, int b) {
        return (a * b) / gcd(a, b);
    }
}

public class SegmentTreeGcdLcmExample20 {
    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8};

        SegmentTreeGCD gcdTree = new SegmentTreeGCD(arr);
        SegmentTreeLCM lcmTree = new SegmentTreeLCM(arr);

        System.out.println("GCD (1 to 3): " +
            gcdTree.query(1, 0, arr.length - 1, 1, 3));

        System.out.println("LCM (1 to 3): " +
            lcmTree.query(1, 0, arr.length - 1, 1, 3));

        // Update index 2 → value = 10
        gcdTree.update(1, 0, arr.length - 1, 2, 10);
        lcmTree.update(1, 0, arr.length - 1, 2, 10);

        System.out.println("After Update GCD: " +
            gcdTree.query(1, 0, arr.length - 1, 1, 3));

        System.out.println("After Update LCM: " +
            lcmTree.query(1, 0, arr.length - 1, 1, 3));
    }
}