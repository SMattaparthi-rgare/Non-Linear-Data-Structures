class ImplicitSegmentTree {

    static class Node {
        long sum, lazy;
        Node left, right;
    }

    Node root;
    int start, end;

    ImplicitSegmentTree(int start, int end) {
        this.start = start;
        this.end = end;
        root = new Node();
    }

    // 🔥 Apply lazy
    void propagate(Node node, int start, int end) {
        if (node.lazy != 0) {

            node.sum += (end - start + 1) * node.lazy;

            if (start != end) {
                if (node.left == null) node.left = new Node();
                if (node.right == null) node.right = new Node();

                node.left.lazy += node.lazy;
                node.right.lazy += node.lazy;
            }

            node.lazy = 0;
        }
    }

    // Range Update
    void update(Node node, int start, int end, int l, int r, int val) {

        propagate(node, start, end);

        if (start > r || end < l)
            return;

        if (start >= l && end <= r) {
            node.sum += (end - start + 1) * val;

            if (start != end) {
                if (node.left == null) node.left = new Node();
                if (node.right == null) node.right = new Node();

                node.left.lazy += val;
                node.right.lazy += val;
            }
            return;
        }

        int mid = (start + end) / 2;

        if (node.left == null) node.left = new Node();
        if (node.right == null) node.right = new Node();

        update(node.left, start, mid, l, r, val);
        update(node.right, mid + 1, end, l, r, val);

        long leftSum = node.left.sum;
        long rightSum = node.right.sum;

        node.sum = leftSum + rightSum;
    }

    // Range Query
    long query(Node node, int start, int end, int l, int r) {

        if (node == null || start > r || end < l)
            return 0;

        propagate(node, start, end);

        if (start >= l && end <= r)
            return node.sum;

        int mid = (start + end) / 2;

        return query(node.left, start, mid, l, r)
             + query(node.right, mid + 1, end, l, r);
    }
}

public class SegmentTreeStructuralVariantsImplicit30 {
    public static void main(String[] args) {

        // Very large range
        ImplicitSegmentTree st = new ImplicitSegmentTree(0, 1000000000);

        // Range updates
        st.update(st.root, 0, 1000000000, 1, 5, 10);
        st.update(st.root, 0, 1000000000, 3, 8, 5);

        // Queries
        System.out.println("Sum (1-5): " +
            st.query(st.root, 0, 1000000000, 1, 5));

        System.out.println("Sum (1-8): " +
            st.query(st.root, 0, 1000000000, 1, 8));
    }
}