class FenwickTree {

    int[] bit;
    int n;

    FenwickTree(int n) {
        this.n = n;
        bit = new int[n + 1]; // 1-based indexing
    }

    // 🔥 Increase frequency of value i
    void update(int i, int val) {
        while (i <= n) {
            bit[i] += val;
            i += (i & -i);
        }
    }

    // 🔥 Prefix frequency (1 to i)
    int query(int i) {
        int sum = 0;

        while (i > 0) {
            sum += bit[i];
            i -= (i & -i);
        }

        return sum;
    }

    // 🔥 Frequency in range [l, r]
    int rangeQuery(int l, int r) {
        return query(r) - query(l - 1);
    }
}

public class FenwickTreeFrequencyCount38 {
    public static void main(String[] args) {

        int[] arr = {1, 3, 3, 2, 1, 3};

        FenwickTree ft = new FenwickTree(5); // assuming values 1–5

        // Build frequency BIT
        for (int val : arr) {
            ft.update(val, 1);
        }

        System.out.println("Frequency of 3: " +
            ft.rangeQuery(3, 3));

        System.out.println("Frequency of 1 to 3: " +
            ft.rangeQuery(1, 3));

        // Add new element 2
        ft.update(2, 1);

        System.out.println("After update, frequency of 2: " +
            ft.rangeQuery(2, 2));
    }
}