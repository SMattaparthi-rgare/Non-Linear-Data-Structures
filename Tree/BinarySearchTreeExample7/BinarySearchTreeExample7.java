package BinarySearchTreeExample7;

class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class BinarySearchTreeExample7 {

    // Insert into BST
    public static Node insert(Node root, int data) {
        if (root == null) {
            return new Node(data);
        }

        if (data < root.data) {
            root.left = insert(root.left, data);
        } else if (data > root.data) {
            root.right = insert(root.right, data);
        }

        return root;
    }

    // Search in BST
    public static boolean search(Node root, int key) {
        if (root == null) return false;

        if (key == root.data) return true;
        else if (key < root.data) return search(root.left, key);
        else return search(root.right, key);
    }

    // Inorder Traversal (Sorted Output)
    public static void inorder(Node root) {
        if (root == null) return;

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {

        Node root = null;

        // Insert elements
        int[] values = {50, 30, 70, 20, 40, 60, 80};
        for (int val : values) {
            root = insert(root, val);
        }

        // Display BST
        System.out.print("Inorder Traversal: ");
        inorder(root);

        // Search operation
        int key = 40;
        if (search(root, key)) {
            System.out.println("\n" + key + " found in BST");
        } else {
            System.out.println("\n" + key + " not found in BST");
        }
    }
}