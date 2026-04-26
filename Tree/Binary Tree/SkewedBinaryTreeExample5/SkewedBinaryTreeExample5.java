package SkewedBinaryTreeExample5;

class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class SkewedBinaryTreeExample5 {

    // Inorder Traversal
    public static void inorder(Node node) {
        if (node == null) return;

        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }

    public static void main(String[] args) {

        // 🔹 Left Skewed Tree
        Node leftRoot = new Node(1);
        leftRoot.left = new Node(2);
        leftRoot.left.left = new Node(3);
        leftRoot.left.left.left = new Node(4);

        System.out.print("Left Skewed Tree (Inorder): ");
        inorder(leftRoot);

        // 🔹 Right Skewed Tree
        Node rightRoot = new Node(1);
        rightRoot.right = new Node(2);
        rightRoot.right.right = new Node(3);
        rightRoot.right.right.right = new Node(4);

        System.out.print("\nRight Skewed Tree (Inorder): ");
        inorder(rightRoot);
    }
}