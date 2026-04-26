import java.util.ArrayList;
import java.util.List;

class BStarNode {
    List<Integer> keys = new ArrayList<>();
    List<BStarNode> children = new ArrayList<>();
    boolean isLeaf;

    BStarNode(boolean isLeaf) {
        this.isLeaf = isLeaf;
    }
}

public class BStarTreeExample15 {

    private BStarNode root;
    private int maxKeys;

    public BStarTreeExample15(int maxKeys) {
        this.root = new BStarNode(true);
        this.maxKeys = maxKeys;
    }

    // Insert key
    public void insert(int key) {
        insertInternal(root, key);

        if (root.keys.size() > maxKeys) {
            splitRoot();
        }
    }

    // Internal insert
    private void insertInternal(BStarNode node, int key) {
        if (node.isLeaf) {
            insertSorted(node.keys, key);
        } else {
            int i = findChildIndex(node, key);
            insertInternal(node.children.get(i), key);

            if (node.children.get(i).keys.size() > maxKeys) {
                handleOverflow(node, i);
            }
        }
    }

    // Insert in sorted order
    private void insertSorted(List<Integer> list, int key) {
        int i = 0;
        while (i < list.size() && key > list.get(i)) i++;
        list.add(i, key);
    }

    // Find child index
    private int findChildIndex(BStarNode node, int key) {
        int i = 0;
        while (i < node.keys.size() && key > node.keys.get(i)) i++;
        return i;
    }

    // Handle overflow with redistribution or split
    private void handleOverflow(BStarNode parent, int index) {
        BStarNode child = parent.children.get(index);

        // Try redistribute with right sibling
        if (index + 1 < parent.children.size()) {
            BStarNode sibling = parent.children.get(index + 1);

            if (sibling.keys.size() < maxKeys) {
                // Redistribute
                sibling.keys.add(0, parent.keys.get(index));
                parent.keys.set(index, child.keys.remove(child.keys.size() - 1));
                return;
            }
        }

        // Otherwise split
        splitChild(parent, index);
    }

    // Split child node
    private void splitChild(BStarNode parent, int index) {
        BStarNode child = parent.children.get(index);
        int mid = child.keys.size() / 2;

        BStarNode newNode = new BStarNode(child.isLeaf);

        newNode.keys.addAll(child.keys.subList(mid + 1, child.keys.size()));
        int midKey = child.keys.get(mid);

        child.keys = new ArrayList<>(child.keys.subList(0, mid));

        parent.keys.add(index, midKey);
        parent.children.add(index + 1, newNode);
    }

    // Split root
    private void splitRoot() {
        BStarNode oldRoot = root;
        BStarNode newRoot = new BStarNode(false);

        root = newRoot;
        newRoot.children.add(oldRoot);

        splitChild(newRoot, 0);
    }

    // Traverse
    public void traverse() {
        traverseNode(root);
    }

    private void traverseNode(BStarNode node) {
        int i;
        for (i = 0; i < node.keys.size(); i++) {
            if (!node.isLeaf)
                traverseNode(node.children.get(i));
            System.out.print(node.keys.get(i) + " ");
        }
        if (!node.isLeaf)
            traverseNode(node.children.get(i));
    }

    public static void main(String[] args) {

        BStarTreeExample15 tree = new BStarTreeExample15(3);

        int[] values = {10, 20, 5, 6, 12, 30, 7, 17};

        for (int val : values) {
            tree.insert(val);
        }

        System.out.print("B* Tree Traversal: ");
        tree.traverse();
    }
}