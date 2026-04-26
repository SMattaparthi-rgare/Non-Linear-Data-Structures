package PerfectBinaryTreeExample4;

class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class PerfectBinaryTreeExample4 {

    // Function to calculate depth (leftmost path)
    public static int findDepth(Node node) {
        int depth = 0;
        while (node != null) {
            depth++;
            node = node.left;
        }
        return depth;
    }

    // Function to check Perfect Binary Tree
    public static boolean isPerfect(Node node, int depth, int level) {

        // Empty tree
        if (node == null) return true;

        // Leaf node
        if (node.left == null && node.right == null) {
            return depth == level + 1;
        }

        // If one child is missing
        if (node.left == null || node.right == null) {
            return false;
        }

        // Check recursively
        return isPerfect(node.left, depth, level + 1) &&
               isPerfect(node.right, depth, level + 1);
    }

    // Inorder traversal
    public static void inorder(Node node) {
        if (node == null) return;

        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }

    public static void main(String[] args) {

        // Constructing Perfect Binary Tree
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

        int depth = findDepth(root);

        // Check Perfect Binary Tree
        if (isPerfect(root, depth, 0)) {
            System.out.println("\nThis is a Perfect Binary Tree");
        } else {
            System.out.println("\nThis is NOT a Perfect Binary Tree");
        }
    }
}