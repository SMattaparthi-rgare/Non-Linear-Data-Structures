class Node {
    int start, end;
    int sum;
    Node left, right;

    Node(int start, int end) {
        this.start = start;
        this.end = end;
    }
}

class RangeTree {

    Node root;
    int[] arr;

    RangeTree(int[] arr) {
        this.arr = arr;
        this.root = build(0, arr.length - 1);
    }

    // Build tree
    Node build(int l, int r) {

        Node node = new Node(l, r);

        if (l == r) {
            node.sum = arr[l];
            return node;
        }

        int mid = (l + r) / 2;

        node.left = build(l, mid);
        node.right = build(mid + 1, r);

        node.sum = node.left.sum + node.right.sum;

        return node;
    }

    // Query sum in range
    int query(Node node, int l, int r) {

        if (node.end < l || node.start > r)
            return 0;

        if (node.start >= l && node.end <= r)
            return node.sum;

        return query(node.left, l, r)
             + query(node.right, l, r);
    }
}

public class Dimensions1DRangeTree53 {
    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8, 10};

        RangeTree tree = new RangeTree(arr);

        System.out.println("Sum (1-3): " +
            tree.query(tree.root, 1, 3));

        System.out.println("Sum (0-4): " +
            tree.query(tree.root, 0, 4));
    }
}