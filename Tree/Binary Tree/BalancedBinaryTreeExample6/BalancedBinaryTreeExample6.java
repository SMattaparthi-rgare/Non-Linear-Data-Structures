package BalancedBinaryTreeExample6;

class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class BalancedBinaryTreeExample6 {

    // Function to check balance and return height
    public static int checkHeight(Node node) {

        // Base case
        if (node == null) return 0;

        // Check left subtree
        int leftHeight = checkHeight(node.left);
        if (leftHeight == -1) return -1;

        // Check right subtree
        int rightHeight = checkHeight(node.right);
        if (rightHeight == -1) return -1;

        // Check balance condition
        if (Math.abs(leftHeight - rightHeight) > 1) {
            return -1; // Not balanced
        }

        // Return height
        return Math.max(leftHeight, rightHeight) + 1;
    }

    // Wrapper function
    public static boolean isBalanced(Node root) {
        return checkHeight(root) != -1;
    }

    // Inorder traversal
    public static void inorder(Node node) {
        if (node == null) return;

        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }

    public static void main(String[] args) {

        // Constructing a Balanced Binary Tree
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        // Display tree
        System.out.print("Inorder Traversal: ");
        inorder(root);

        // Check balance
        if (isBalanced(root)) {
            System.out.println("\nThis is a Balanced Binary Tree");
        } else {
            System.out.println("\nThis is NOT a Balanced Binary Tree");
        }
    }
}