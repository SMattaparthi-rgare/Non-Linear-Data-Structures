package RedBlackTreeExample9;

class Node {
    int data;
    Node left, right, parent;
    boolean isRed;

    Node(int data) {
        this.data = data;
        this.isRed = true; // New node is always RED
    }
}

public class RedBlackTreeExample9 {

    private Node root;

    // Left Rotation
    private void leftRotate(Node x) {
        Node y = x.right;
        x.right = y.left;

        if (y.left != null)
            y.left.parent = x;

        y.parent = x.parent;

        if (x.parent == null)
            root = y;
        else if (x == x.parent.left)
            x.parent.left = y;
        else
            x.parent.right = y;

        y.left = x;
        x.parent = y;
    }

    // Right Rotation
    private void rightRotate(Node y) {
        Node x = y.left;
        y.left = x.right;

        if (x.right != null)
            x.right.parent = y;

        x.parent = y.parent;

        if (y.parent == null)
            root = x;
        else if (y == y.parent.left)
            y.parent.left = x;
        else
            y.parent.right = x;

        x.right = y;
        y.parent = x;
    }

    // Insert Node
    public void insert(int data) {
        Node node = new Node(data);
        root = bstInsert(root, node);
        fixViolation(node);
    }

    // Standard BST Insert
    private Node bstInsert(Node root, Node node) {
        if (root == null)
            return node;

        if (node.data < root.data) {
            root.left = bstInsert(root.left, node);
            root.left.parent = root;
        } else if (node.data > root.data) {
            root.right = bstInsert(root.right, node);
            root.right.parent = root;
        }

        return root;
    }

    // Fix Red-Black violations
    private void fixViolation(Node node) {
        Node parent, grandparent;

        while (node != root && node.parent.isRed) {

            parent = node.parent;
            grandparent = parent.parent;

            // Parent is left child
            if (parent == grandparent.left) {
                Node uncle = grandparent.right;

                // Case 1: Uncle is RED → Recolor
                if (uncle != null && uncle.isRed) {
                    parent.isRed = false;
                    uncle.isRed = false;
                    grandparent.isRed = true;
                    node = grandparent;
                } else {
                    // Case 2: Left-Right
                    if (node == parent.right) {
                        leftRotate(parent);
                        node = parent;
                        parent = node.parent;
                    }
                    // Case 3: Left-Left
                    rightRotate(grandparent);
                    parent.isRed = false;
                    grandparent.isRed = true;
                    node = parent;
                }
            } else { // Parent is right child
                Node uncle = grandparent.left;

                if (uncle != null && uncle.isRed) {
                    parent.isRed = false;
                    uncle.isRed = false;
                    grandparent.isRed = true;
                    node = grandparent;
                } else {
                    if (node == parent.left) {
                        rightRotate(parent);
                        node = parent;
                        parent = node.parent;
                    }
                    leftRotate(grandparent);
                    parent.isRed = false;
                    grandparent.isRed = true;
                    node = parent;
                }
            }
        }

        root.isRed = false; // Root always BLACK
    }

    // Inorder Traversal (with color)
    public void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.data + "(" + (node.isRed ? "R" : "B") + ") ");
            inorder(node.right);
        }
    }

    public Node getRoot() {
        return root;
    }

    public static void main(String[] args) {

        RedBlackTreeExample9 tree = new RedBlackTreeExample9();

        int[] values = {10, 20, 30, 15, 25, 5};

        for (int val : values) {
            tree.insert(val);
        }

        System.out.print("Inorder Traversal with Colors: ");
        tree.inorder(tree.getRoot());
    }
}