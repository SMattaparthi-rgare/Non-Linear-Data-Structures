import java.util.*;

class PersistentSegmentTree {

    static class Node {
        int sum;
        Node left, right;

        Node(int sum) {
            this.sum = sum;
        }

        Node(Node left, Node right) {
            this.left = left;
            this.right = right;
            this.sum = (left != null ? left.sum : 0) +
                       (right != null ? right.sum : 0);
        }
    }

    int n;
    List<Node> versions = new ArrayList<>();

    PersistentSegmentTree(int[] arr) {
        n = arr.length;
        Node root = build(arr, 0, n - 1);
        versions.add(root); // version 0
    }

    // Build initial tree
    Node build(int[] arr, int start, int end) {
        if (start == end)
            return new Node(arr[start]);

        int mid = (start + end) / 2;

        Node left = build(arr, start, mid);
        Node right = build(arr, mid + 1, end);

        return new Node(left, right);
    }

    // Update → creates new version
    Node update(Node prev, int start, int end, int idx, int val) {

        if (start == end)
            return new Node(val);

        int mid = (start + end) / 2;

        if (idx <= mid) {
            Node newLeft = update(prev.left, start, mid, idx, val);
            return new Node(newLeft, prev.right);
        } else {
            Node newRight = update(prev.right, mid + 1, end, idx, val);
            return new Node(prev.left, newRight);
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

public class PersistentSegmentTreeMultipleVersions31 {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4};

        PersistentSegmentTree pst = new PersistentSegmentTree(arr);

        // Version 0
        System.out.println("Version 0 Sum (0-3): " +
            pst.query(pst.versions.get(0), 0, 3, 0, 3));

        // Create Version 1 (update index 2 → 10)
     //   Node newRoot = pst.update(pst.versions.get(0), 0, 3, 2, 10);
     PersistentSegmentTree.Node newRoot =
        pst.update(pst.versions.get(0), 0, 3, 2, 10);
        pst.versions.add(newRoot);

        System.out.println("Version 1 Sum (0-3): " +
            pst.query(pst.versions.get(1), 0, 3, 0, 3));

        // Old version still intact
        System.out.println("Version 0 Again: " +
            pst.query(pst.versions.get(0), 0, 3, 0, 3));
    }
}