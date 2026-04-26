package Tree.RangeQueryTree.RangeTree.Types;

class DynamicNode {
    int val;
    DynamicNode left, right;

    DynamicNode(int val) {
        this.val = val;
    }
}

class DynamicRangeTree {

    DynamicNode root;

    // Insert (Dynamic update)
    DynamicNode insert(DynamicNode node, int val) {

        if (node == null)
            return new DynamicNode(val);

        if (val < node.val)
            node.left = insert(node.left, val);
        else
            node.right = insert(node.right, val);

        return node;
    }

    // Build dynamically
    void insert(int val) {
        root = insert(root, val);
    }

    // Range count query (simple traversal)
    int countInRange(DynamicNode node, int l, int r) {

        if (node == null) return 0;

        int count = 0;

        if (node.val >= l && node.val <= r)
            count = 1;

        return count +
            countInRange(node.left, l, r) +
            countInRange(node.right, l, r);
    }
}

public class DynamicRangeTree58 {
    public static void main(String[] args) {

        DynamicRangeTree tree = new DynamicRangeTree();

        tree.insert(5);
        tree.insert(2);
        tree.insert(8);
        tree.insert(10);

        System.out.println("Count (3-9): " +
            tree.countInRange(tree.root, 3, 9));
    }
}