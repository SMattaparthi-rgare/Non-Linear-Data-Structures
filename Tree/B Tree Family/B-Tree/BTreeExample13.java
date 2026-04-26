class BTreeNode {
    int[] keys;       // keys
    int t;            // minimum degree
    BTreeNode[] C;    // children
    int n;            // current number of keys
    boolean leaf;     // is leaf node

    // Constructor
    BTreeNode(int t, boolean leaf) {
        this.t = t;
        this.leaf = leaf;
        this.keys = new int[2 * t - 1];
        this.C = new BTreeNode[2 * t];
        this.n = 0;
    }

    // Traverse the tree
    void traverse() {
        int i;
        for (i = 0; i < n; i++) {
            if (!leaf)
                C[i].traverse();
            System.out.print(keys[i] + " ");
        }

        if (!leaf)
            C[i].traverse();
    }

    // Insert into non-full node
    void insertNonFull(int k) {
        int i = n - 1;

        if (leaf) {
            // Insert key in sorted order
            while (i >= 0 && keys[i] > k) {
                keys[i + 1] = keys[i];
                i--;
            }
            keys[i + 1] = k;
            n++;
        } else {
            while (i >= 0 && keys[i] > k)
                i--;

            if (C[i + 1].n == 2 * t - 1) {
                splitChild(i + 1, C[i + 1]);

                if (keys[i + 1] < k)
                    i++;
            }
            C[i + 1].insertNonFull(k);
        }
    }

    // Split child
    void splitChild(int i, BTreeNode y) {
        BTreeNode z = new BTreeNode(y.t, y.leaf);
        z.n = t - 1;

        for (int j = 0; j < t - 1; j++)
            z.keys[j] = y.keys[j + t];

        if (!y.leaf) {
            for (int j = 0; j < t; j++)
                z.C[j] = y.C[j + t];
        }

        y.n = t - 1;

        for (int j = n; j >= i + 1; j--)
            C[j + 1] = C[j];

        C[i + 1] = z;

        for (int j = n - 1; j >= i; j--)
            keys[j + 1] = keys[j];

        keys[i] = y.keys[t - 1];
        n++;
    }
}

public class BTreeExample13 {
    BTreeNode root;
    int t; // minimum degree

    // Constructor
    BTreeExample13(int t) {
        this.root = null;
        this.t = t;
    }

    // Traverse
    void traverse() {
        if (root != null)
            root.traverse();
    }

    // Insert
    void insert(int k) {

        if (root == null) {
            root = new BTreeNode(t, true);
            root.keys[0] = k;
            root.n = 1;
        } else {
            if (root.n == 2 * t - 1) {
                BTreeNode s = new BTreeNode(t, false);
                s.C[0] = root;
                s.splitChild(0, root);

                int i = 0;
                if (s.keys[0] < k)
                    i++;

                s.C[i].insertNonFull(k);
                root = s;
            } else {
                root.insertNonFull(k);
            }
        }
    }

    public static void main(String[] args) {

        BTreeExample13 t = new BTreeExample13(3); // Degree 3

        int[] values = {10, 20, 5, 6, 12, 30, 7, 17};

        for (int val : values) {
            t.insert(val);
        }

        System.out.print("Traversal of B-Tree: ");
        t.traverse();
    }
}