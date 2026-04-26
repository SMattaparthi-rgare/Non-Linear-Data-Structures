import java.util.*;

class PersistentST {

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

    // Constructor
    PersistentST(int[] arr) {
        n = arr.length;
        Node root = build(arr, 0, n - 1);
        versions.add(root); // Version 0
    }

    // Build
    Node build(int[] arr, int start, int end) {
        if (start == end)
            return new Node(arr[start]);

        int mid = (start + end) / 2;

        Node left = build(arr, start, mid);
        Node right = build(arr, mid + 1, end);

        return new Node(left, right);
    }

    // Immutable Update → returns new version root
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

    // Query ANY version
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

public class PersistentSegmentTreeQueryOldVersions33{
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4};

        PersistentST pst = new PersistentST(arr);

        // Version 1 → update index 2 → 10
        PersistentST.Node v1 =
            pst.update(pst.versions.get(0), 0, 3, 2, 10);
        pst.versions.add(v1);

        // Version 2 → update index 0 → 5
        PersistentST.Node v2 =
            pst.update(pst.versions.get(1), 0, 3, 0, 5);
        pst.versions.add(v2);

        // Query different versions
        System.out.println("V0 Sum (0-3): " +
            pst.query(pst.versions.get(0), 0, 3, 0, 3));

        System.out.println("V1 Sum (0-3): " +
            pst.query(pst.versions.get(1), 0, 3, 0, 3));

        System.out.println("V2 Sum (0-3): " +
            pst.query(pst.versions.get(2), 0, 3, 0, 3));

        // Partial query
        System.out.println("V1 Sum (1-2): " +
            pst.query(pst.versions.get(1), 0, 3, 1, 2));
    }
}