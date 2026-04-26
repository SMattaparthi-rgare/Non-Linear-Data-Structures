class FenwickTree {

    int[] bit;
    int n;

    FenwickTree(int n) {
        this.n = n;
        bit = new int[n + 1]; // 1-based indexing
    }

    // Update index i by value
    void update(int i, int val) {
        while (i <= n) {
            bit[i] += val;
            i += (i & -i); // move to next responsible node
        }
    }

    // Prefix Sum from 1 to i
    int query(int i) {
        int sum = 0;

        while (i > 0) {
            sum += bit[i];
            i -= (i & -i); // move to parent range
        }

        return sum;
    }

    // Range sum [l, r]
    int rangeQuery(int l, int r) {
        return query(r) - query(l - 1);
    }
}

public class FenwickTreeBasicPrefixSum37 {
    public static void main(String[] args) {

        int[] arr = {0, 1, 3, 5, 7}; // 1-based

        FenwickTree ft = new FenwickTree(4);

        // Build BIT
        for (int i = 1; i <= 4; i++) {
            ft.update(i, arr[i]);
        }

        System.out.println("Prefix Sum (1-3): " +
            ft.query(3));

        System.out.println("Range Sum (2-4): " +
            ft.rangeQuery(2, 4));

        // Update index 2 by +2
        ft.update(2, 2);

        System.out.println("After update (1-3): " +
            ft.query(3));
    }
}