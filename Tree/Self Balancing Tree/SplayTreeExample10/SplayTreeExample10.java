package SplayTreeExample10;

class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class SplayTreeExample10 {

    // Right Rotate
    static Node rightRotate(Node x) {
        Node y = x.left;
        x.left = y.right;
        y.right = x;
        return y;
    }

    // Left Rotate
    static Node leftRotate(Node x) {
        Node y = x.right;
        x.right = y.left;
        y.left = x;
        return y;
    }

    // Splay operation
    static Node splay(Node root, int key) {

        if (root == null || root.data == key)
            return root;

        // Key lies in left subtree
        if (key < root.data) {

            if (root.left == null) return root;

            // Zig-Zig (Left Left)
            if (key < root.left.data) {
                root.left.left = splay(root.left.left, key);
                root = rightRotate(root);
            }

            // Zig-Zag (Left Right)
            else if (key > root.left.data) {
                root.left.right = splay(root.left.right, key);
                if (root.left.right != null)
                    root.left = leftRotate(root.left);
            }

            return (root.left == null) ? root : rightRotate(root);
        }

        // Key lies in right subtree
        else {

            if (root.right == null) return root;

            // Zig-Zig (Right Right)
            if (key > root.right.data) {
                root.right.right = splay(root.right.right, key);
                root = leftRotate(root);
            }

            // Zig-Zag (Right Left)
            else if (key < root.right.data) {
                root.right.left = splay(root.right.left, key);
                if (root.right.left != null)
                    root.right = rightRotate(root.right);
            }

            return (root.right == null) ? root : leftRotate(root);
        }
    }

    // Insert
    static Node insert(Node root, int key) {

        if (root == null)
            return new Node(key);

        root = splay(root, key);

        if (root.data == key)
            return root;

        Node newNode = new Node(key);

        if (key < root.data) {
            newNode.right = root;
            newNode.left = root.left;
            root.left = null;
        } else {
            newNode.left = root;
            newNode.right = root.right;
            root.right = null;
        }

        return newNode;
    }

    // Search
    static Node search(Node root, int key) {
        return splay(root, key);
    }

    // Inorder Traversal
    static void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    public static void main(String[] args) {

        Node root = null;

        int[] values = {10, 20, 30, 40, 50, 25};

        for (int val : values) {
            root = insert(root, val);
        }

        System.out.print("Inorder Traversal: ");
        inorder(root);

        // Search operation
        root = search(root, 25);

        System.out.println("\nAfter searching 25, new root: " + root.data);
    }
}