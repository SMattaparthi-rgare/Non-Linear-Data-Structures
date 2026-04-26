package CompleteBinaryTreeExample3;
import java.util.LinkedList;
import java.util.Queue;

class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class CompleteBinaryTreeExample3 {

    // Function to check Complete Binary Tree
    public static boolean isCompleteBinaryTree(Node root) {
        if (root == null) return true;

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        boolean foundNull = false;

        while (!queue.isEmpty()) {
            Node current = queue.poll();

            if (current == null) {
                foundNull = true;
            } else {
                // If we found null before and now see a node → NOT complete
                if (foundNull) return false;

                queue.add(current.left);
                queue.add(current.right);
            }
        }

        return true;
    }

    // Level Order Traversal (for display)
    public static void levelOrder(Node root) {
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            Node temp = queue.poll();
            System.out.print(temp.data + " ");

            if (temp.left != null) queue.add(temp.left);
            if (temp.right != null) queue.add(temp.right);
        }
    }

    public static void main(String[] args) {

        // Constructing Complete Binary Tree
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);

        // Display tree (Level Order)
        System.out.print("Level Order Traversal: ");
        levelOrder(root);

        // Check Complete Binary Tree
        if (isCompleteBinaryTree(root)) {
            System.out.println("\nThis is a Complete Binary Tree");
        } else {
            System.out.println("\nThis is NOT a Complete Binary Tree");
        }
    }
}