class FenwickTree2 {

    int[] bit1, bit2;
    int n;

    FenwickTree2(int n) {
        this.n = n;
        bit1 = new int[n + 2];
        bit2 = new int[n + 2];
    }

    // 🔥 Internal update
    void update(int[] bit, int i, int val) {
        while (i <= n) {
            bit[i] += val;
            i += (i & -i);
        }
    }

    // 🔥 Prefix sum helper
    int query(int[] bit, int i) {
        int sum = 0;

        while (i > 0) {
            sum += bit[i];
            i -= (i & -i);
        }

        return sum;
    }

    // 🔥 Range Update [l, r] + val
    void rangeUpdate(int l, int r, int val) {

        update(bit1, l, val);
        update(bit1, r + 1, -val);

        update(bit2, l, val * (l - 1));
        update(bit2, r + 1, -val * r);
    }

    // 🔥 Prefix sum
    int prefixSum(int i) {
        return query(bit1, i) * i - query(bit2, i);
    }

    // 🔥 Range query
    int rangeQuery(int l, int r) {
        return prefixSum(r) - prefixSum(l - 1);
    }
}

public class FenwickTreeRangeUpdateRangeQuery41 {
    public static void main(String[] args) {

        FenwickTree2 ft = new FenwickTree2(10);

        // 🔥 Add 5 to [2, 6]
        ft.rangeUpdate(2, 6, 5);

        // 🔥 Add 3 to [4, 8]
        ft.rangeUpdate(4, 8, 3);

        System.out.println("Sum (1-5): " +
            ft.rangeQuery(1, 5));

        System.out.println("Sum (3-7): " +
            ft.rangeQuery(3, 7));

        System.out.println("Sum (6-10): " +
            ft.rangeQuery(6, 10));
    }
}