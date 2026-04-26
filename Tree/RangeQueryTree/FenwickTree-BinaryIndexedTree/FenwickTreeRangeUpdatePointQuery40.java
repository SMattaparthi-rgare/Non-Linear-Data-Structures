class FenwickTree1 {

    int[] bit;
    int n;

    FenwickTree1(int n) {
        this.n = n;
        bit = new int[n + 2];
    }

    // Internal update
    void update(int i, int val) {
        while (i <= n) {
            bit[i] += val;
            i += (i & -i);
        }
    }

    // Prefix query → gives value at index
    int query(int i) {
        int sum = 0;

        while (i > 0) {
            sum += bit[i];
            i -= (i & -i);
        }

        return sum;
    }

    // Range update: add val to [l, r]
    void rangeUpdate(int l, int r, int val) {
        update(l, val);
        update(r + 1, -val);
    }

    // Point query
    int pointQuery(int i) {
        return query(i);
    }
}

public class FenwickTreeRangeUpdatePointQuery40 {
    public static void main(String[] args) {

        FenwickTree1 ft = new FenwickTree1(10);

        // Add 5 to range [2, 6]
        ft.rangeUpdate(2, 6, 5);

        // Add 3 to range [4, 8]
        ft.rangeUpdate(4, 8, 3);

        // Point queries
        System.out.println("Value at index 3: " +
            ft.pointQuery(3));

        System.out.println("Value at index 5: " +
            ft.pointQuery(5));

        System.out.println("Value at index 7: " +
            ft.pointQuery(7));
    }
}