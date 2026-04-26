
class ImmutablePersistentST {

    // Node is effectively immutable after creation
    static class Node {
        final int sum;
        final Node left, right;

        Node(int sum, Node left, Node right) {
            this.sum = sum;
            this.left = left;
            this.right = right;
        }
    }

    int n;

    ImmutablePersistentST(int n) {
        this.n = n;
    }

    // Build initial version
    Node build(int[] arr, int start, int end) {
        if (start == end) {
            return new Node(arr[start], null, null);
        }

        int mid = (start + end) / 2;

        Node left = build(arr, start, mid);
        Node right = build(arr, mid + 1, end);

        return new Node(left.sum + right.sum, left, right);
    }

    // Immutable Update → returns NEW root
    Node updateImmutable(Node prev, int start, int end, int idx, int val) {

        if (start == end) {
            // Create NEW leaf node
            return new Node(val, null, null);
        }

        int mid = (start + end) / 2;

        if (idx <= mid) {
            // Copy left path
            Node newLeft = updateImmutable(prev.left, start, mid, idx, val);
            // Reuse right
            return new Node(newLeft.sum + prev.right.sum, newLeft, prev.right);
        } else {
            // Reuse left
            Node newRight = updateImmutable(prev.right, mid + 1, end, idx, val);
            return new Node(prev.left.sum + newRight.sum, prev.left, newRight);
        }
    }

    // Query
    int query(Node node, int start, int end, int l, int r) {

        if (node == null || start > r || end < l)
            return 0;

        if (start >= l && end <= r)
            return node.sum;

        int mid = (start + end) / 2;

        return query(node.left, start, mid, l, r) +
               query(node.right, mid + 1, end, l, r);
    }
}

public class PersistentSegmentTreeImmutableVariants32 {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4};

        ImmutablePersistentST pst = new ImmutablePersistentST(arr.length);

        // Version 0
        ImmutablePersistentST.Node v0 = pst.build(arr, 0, 3);

        // Version 1 (update index 2 → 10)
        ImmutablePersistentST.Node v1 =
            pst.updateImmutable(v0, 0, 3, 2, 10);

        // Version 2 (update index 0 → 5)
        ImmutablePersistentST.Node v2 =
            pst.updateImmutable(v1, 0, 3, 0, 5);

        // Queries
        System.out.println("V0 Sum (0-3): " + pst.query(v0, 0, 3, 0, 3));
        System.out.println("V1 Sum (0-3): " + pst.query(v1, 0, 3, 0, 3));
        System.out.println("V2 Sum (0-3): " + pst.query(v2, 0, 3, 0, 3));

        // Old versions unchanged
        System.out.println("V0 again: " + pst.query(v0, 0, 3, 0, 3));
    }
}