class FenwickTree3 {

    int[] bit;
    int n;

    FenwickTree3(int n) {
        this.n = n;
        bit = new int[n + 1]; // 1-based indexing
    }

    //  Update using binary jump
    void update(int i, int val) {

        while (i <= n) {
            bit[i] += val;

            //  jump to next responsible node
            i += (i & -i);
        }
    }

    //  Query using binary backtracking
    int query(int i) {

        int sum = 0;

        while (i > 0) {
            sum += bit[i];

            // 👉 jump to parent range
            i -= (i & -i);
        }

        return sum;
    }

    //  Range sum
    int rangeQuery(int l, int r) {
        return query(r) - query(l - 1);
    }
}

public class FenwickTreeBinaryIndexManipulation43 {
    public static void main(String[] args) {

        FenwickTree3 ft = new FenwickTree3(10);

        // Build array values
        ft.update(1, 2);
        ft.update(2, 3);
        ft.update(3, 5);
        ft.update(4, 7);

        System.out.println("Prefix Sum (1-4): " +
            ft.query(4));

        System.out.println("Range Sum (2-4): " +
            ft.rangeQuery(2, 4));

        // Update value
        ft.update(3, 2);

        System.out.println("After update (1-4): " +
            ft.query(4));
    }
}