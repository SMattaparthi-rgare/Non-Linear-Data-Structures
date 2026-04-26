package FullBinaryTreeExample2;

class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class FullBinaryTreeExample2 {

    // Function to check Full Binary Tree
    public static boolean isFullBinaryTree(Node node) {

        // Empty tree is full
        if (node == null) {
            return true;
        }

        // If leaf node
        if (node.left == null && node.right == null) {
            return true;
        }

        // If both children exist
        if (node.left != null && node.right != null) {
            return isFullBinaryTree(node.left) &&
                   isFullBinaryTree(node.right);
        }

        // If only one child exists → NOT full
        return false;
    }

    // Inorder traversal to display tree
    public static void inorder(Node node) {
        if (node == null) return;

        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }

    public static void main(String[] args) {

        // Constructing Full Binary Tree
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        root.right.left = new Node(6);
        root.right.right = new Node(7);

        // Display tree
        System.out.print("Inorder Traversal: ");
        inorder(root);

        // Check Full Binary Tree
        if (isFullBinaryTree(root)) {
            System.out.println("\nThis is a Full Binary Tree");
        } else {
            System.out.println("\nThis is NOT a Full Binary Tree");
        }
    }
}