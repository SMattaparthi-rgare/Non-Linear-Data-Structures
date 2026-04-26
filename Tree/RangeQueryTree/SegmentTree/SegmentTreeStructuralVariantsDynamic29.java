class DynamicSegmentTree {

    static class Node {
        int sum;
        Node left, right;
    }

    Node root;
    int start, end;

    DynamicSegmentTree(int start, int end) {
        this.start = start;
        this.end = end;
        root = new Node();
    }

    // Point Update: set index to value
    void update(Node node, int start, int end, int idx, int val) {

        if (start == end) {
            node.sum = val;
            return;
        }

        int mid = (start + end) / 2;

        if (idx <= mid) {
            if (node.left == null)
                node.left = new Node();
            update(node.left, start, mid, idx, val);
        } else {
            if (node.right == null)
                node.right = new Node();
            update(node.right, mid + 1, end, idx, val);
        }

        int leftSum = (node.left != null) ? node.left.sum : 0;
        int rightSum = (node.right != null) ? node.right.sum : 0;

        node.sum = leftSum + rightSum;
    }

    // Query range sum
    int query(Node node, int start, int end, int l, int r) {

        if (node == null || start > r || end < l)
            return 0;

        if (start >= l && end <= r)
            return node.sum;

        int mid = (start + end) / 2;

        return query(node.left, start, mid, l, r)
             + query(node.right, mid + 1, end, l, r);
    }
}

public class SegmentTreeStructuralVariantsDynamic29 {
    public static void main(String[] args) {

        // Range is very large
        DynamicSegmentTree st = new DynamicSegmentTree(0, 1000000000);

        // Update only few indices
        st.update(st.root, 0, 1000000000, 2, 5);
        st.update(st.root, 0, 1000000000, 100000, 10);

        // Query
        System.out.println("Sum (0-10): " +
            st.query(st.root, 0, 1000000000, 0, 10));

        System.out.println("Sum (0-100000): " +
            st.query(st.root, 0, 1000000000, 0, 100000));
    }
}