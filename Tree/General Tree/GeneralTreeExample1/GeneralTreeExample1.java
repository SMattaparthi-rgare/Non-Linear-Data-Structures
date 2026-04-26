package GeneralTreeExample1;
import java.util.ArrayList;
import java.util.List;

// Node class for General Tree
class TreeNode {
    int data;
    List<TreeNode> children;

    // Constructor
    TreeNode(int data) {
        this.data = data;
        this.children = new ArrayList<>();
    }

    // Add child to node
    void addChild(TreeNode child) {
        children.add(child);
    }
}

public class GeneralTreeExample1 {

    // Method to print tree - recursively prints hierarchy (DFS traversal)
    // DFS (Depth-First Search) is a traversal algorithm used to visit nodes in a tree or graph.
    // It explores as deep as possible along a branch before backtracking.
    // DFS is a method of visiting nodes where we go deep into one branch first, then come back and explore other branches.
    // Types of DFS (in Trees)
       // Preorder → Root → Children
       // Inorder → Left → Root → Right (Binary Trees)
       // Postorder → Children → Root
    public static void printTree(TreeNode node, int level) {
        if (node == null) return;

        // Indentation for hierarchy
        for (int i = 0; i < level; i++) {
            System.out.print("  ");
        }

        System.out.println(node.data);

        // Recursive call for children
        for (TreeNode child : node.children) {
            printTree(child, level + 1);
        }
    }

    public static void main(String[] args) {

        // Create nodes
        TreeNode root = new TreeNode(1);
        TreeNode child1 = new TreeNode(2);
        TreeNode child2 = new TreeNode(3);
        TreeNode child3 = new TreeNode(4);
        TreeNode child4 = new TreeNode(5);
        TreeNode child5 = new TreeNode(6);

        // Build tree structure
        root.addChild(child1);
        root.addChild(child2);
        root.addChild(child3);

        child2.addChild(child4);
        child3.addChild(child5);

        // Print tree
        printTree(root, 0);
    }
}