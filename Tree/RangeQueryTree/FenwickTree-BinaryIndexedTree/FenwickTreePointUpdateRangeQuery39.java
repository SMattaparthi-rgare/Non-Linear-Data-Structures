class FenwickTree {

    int[] bit;
    int n;

    FenwickTree(int n) {
        this.n = n;
        bit = new int[n + 1]; // 1-based indexing
    }

    // 🔥 Point Update: add value at index i
    void update(int i, int val) {
        while (i <= n) {
            bit[i] += val;
            i += (i & -i);
        }
    }

    // 🔥 Prefix Sum (1 to i)
    int query(int i) {
        int sum = 0;

        while (i > 0) {
            sum += bit[i];
            i -= (i & -i);
        }

        return sum;
    }

    // 🔥 Range Query (l to r)
    int rangeQuery(int l, int r) {
        return query(r) - query(l - 1);
    }
}

public class FenwickTreePointUpdateRangeQuery39 {
    public static void main(String[] args) {

        int[] arr = {0, 2, 1, 3, 4, 5}; // 1-based indexing

        FenwickTree ft = new FenwickTree(5);

        // Build BIT using point updates
        for (int i = 1; i <= 5; i++) {
            ft.update(i, arr[i]);
        }

        System.out.println("Prefix sum (1-3): " +
            ft.query(3));

        System.out.println("Range sum (2-5): " +
            ft.rangeQuery(2, 5));

        // 🔥 Point update: arr[3] += 2
        ft.update(3, 2);

        System.out.println("After update (1-3): " +
            ft.query(3));
    }
}