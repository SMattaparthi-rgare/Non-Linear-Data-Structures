import java.util.ArrayList;
import java.util.List;

// Node class
class BPlusNode {
    boolean isLeaf;
    List<Integer> keys;
    List<BPlusNode> children;
    BPlusNode next; // pointer to next leaf

    BPlusNode(boolean isLeaf) {
        this.isLeaf = isLeaf;
        keys = new ArrayList<>();
        children = new ArrayList<>();
        next = null;
    }
}

public class BPlusTreeExample14 {

    private BPlusNode root;
    private int maxKeys;

    public BPlusTreeExample14(int maxKeys) {
        this.root = new BPlusNode(true);
        this.maxKeys = maxKeys;
    }

    // Insert
    public void insert(int key) {
        BPlusNode leaf = findLeaf(root, key);
        insertIntoLeaf(leaf, key);

        if (leaf.keys.size() > maxKeys) {
            splitLeaf(leaf);
        }
    }

    // Find leaf node
    private BPlusNode findLeaf(BPlusNode node, int key) {
        if (node.isLeaf) return node;

        int i = 0;
        while (i < node.keys.size() && key > node.keys.get(i))
            i++;

        return findLeaf(node.children.get(i), key);
    }

    // Insert into leaf
    private void insertIntoLeaf(BPlusNode leaf, int key) {
        int i = 0;
        while (i < leaf.keys.size() && key > leaf.keys.get(i))
            i++;
        leaf.keys.add(i, key);
    }

    // Split leaf node
    private void splitLeaf(BPlusNode leaf) {
        int mid = (maxKeys + 1) / 2;

        BPlusNode newLeaf = new BPlusNode(true);
        newLeaf.keys.addAll(leaf.keys.subList(mid, leaf.keys.size()));

        leaf.keys = new ArrayList<>(leaf.keys.subList(0, mid));

        // Link leaves
        newLeaf.next = leaf.next;
        leaf.next = newLeaf;

        // If root
        if (leaf == root) {
            BPlusNode newRoot = new BPlusNode(false);
            newRoot.keys.add(newLeaf.keys.get(0));
            newRoot.children.add(leaf);
            newRoot.children.add(newLeaf);
            root = newRoot;
        } else {
            // For simplicity, ignoring full parent split logic
            insertIntoParent(root, leaf, newLeaf.keys.get(0), newLeaf);
        }
    }

    // Simplified parent insertion
    private void insertIntoParent(BPlusNode node, BPlusNode child, int key, BPlusNode newChild) {
        if (node.isLeaf) return;

        int i = node.children.indexOf(child);
        if (i != -1) {
            node.keys.add(i, key);
            node.children.add(i + 1, newChild);
            return;
        }

        for (BPlusNode c : node.children) {
            insertIntoParent(c, child, key, newChild);
        }
    }

    // Print leaf nodes (linked traversal)
    public void printLeaves() {
        BPlusNode current = root;

        // Go to leftmost leaf
        while (!current.isLeaf) {
            current = current.children.get(0);
        }

        System.out.print("Leaf Nodes: ");
        while (current != null) {
            System.out.print(current.keys + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {

        BPlusTreeExample14 tree = new BPlusTreeExample14(3);

        int[] values = {10, 20, 5, 6, 12, 30, 7, 17};

        for (int val : values) {
            tree.insert(val);
        }

        tree.printLeaves();
    }
}