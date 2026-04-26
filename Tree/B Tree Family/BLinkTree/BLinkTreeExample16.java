import java.util.ArrayList;
import java.util.List;

// Node class
class BLinkNode {
    List<Integer> keys;
    List<BLinkNode> children;
    boolean isLeaf;
    BLinkNode right; // sibling link

    BLinkNode(boolean isLeaf) {
        this.isLeaf = isLeaf;
        keys = new ArrayList<>();
        children = new ArrayList<>();
        right = null;
    }
}

public class BLinkTreeExample16 {

    private BLinkNode root;
    private int maxKeys;

    public BLinkTreeExample16(int maxKeys) {
        this.root = new BLinkNode(true);
        this.maxKeys = maxKeys;
    }

    // Insert
    public void insert(int key) {
        BLinkNode leaf = findLeaf(root, key);
        insertSorted(leaf.keys, key);

        if (leaf.keys.size() > maxKeys) {
            splitNode(leaf);
        }
    }

    // Find leaf
    private BLinkNode findLeaf(BLinkNode node, int key) {
        while (!node.isLeaf) {
            int i = 0;
            while (i < node.keys.size() && key > node.keys.get(i))
                i++;
            node = node.children.get(i);
        }
        return node;
    }

    // Insert in sorted order
    private void insertSorted(List<Integer> list, int key) {
        int i = 0;
        while (i < list.size() && key > list.get(i)) i++;
        list.add(i, key);
    }

    // Split node and maintain right link
    private void splitNode(BLinkNode node) {
        int mid = node.keys.size() / 2;

        BLinkNode newNode = new BLinkNode(node.isLeaf);
        newNode.keys.addAll(node.keys.subList(mid, node.keys.size()));

        node.keys = new ArrayList<>(node.keys.subList(0, mid));

        // Maintain right link
        newNode.right = node.right;
        node.right = newNode;

        // Root split
        if (node == root) {
            BLinkNode newRoot = new BLinkNode(false);
            newRoot.keys.add(newNode.keys.get(0));
            newRoot.children.add(node);
            newRoot.children.add(newNode);
            root = newRoot;
        }
    }

    // Traverse leaves using links
    public void printLeaves() {
        BLinkNode current = root;

        // Go to leftmost leaf
        while (!current.isLeaf) {
            current = current.children.get(0);
        }

        System.out.print("Leaf Nodes (via links): ");
        while (current != null) {
            System.out.print(current.keys + " -> ");
            current = current.right;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {

        BLinkTreeExample16 tree = new BLinkTreeExample16(3);

        int[] values = {10, 20, 5, 6, 12, 30, 7, 17};

        for (int val : values) {
            tree.insert(val);
        }

        tree.printLeaves();
    }
}