class SparseTable1 {

    int[][] st;
    int[] log;
    int n;

    String type; // "gcd", "or", "and"

    SparseTable1(int[] arr, String type) {
        this.n = arr.length;
        this.type = type;

        st = new int[n][20];
        log = new int[n + 1];

        buildLog();
        build(arr);
    }

    void buildLog() {
        log[1] = 0;

        for (int i = 2; i <= n; i++) {
            log[i] = log[i / 2] + 1;
        }
    }

    int combine(int a, int b) {

        if (type.equals("gcd")) {
            return gcd(a, b);
        } else if (type.equals("or")) {
            return a | b;
        } else {
            return a & b;
        }
    }

    int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    void build(int[] arr) {

        for (int i = 0; i < n; i++) {
            st[i][0] = arr[i];
        }

        for (int j = 1; (1 << j) <= n; j++) {
            for (int i = 0; i + (1 << j) <= n; i++) {

                st[i][j] = combine(
                    st[i][j - 1],
                    st[i + (1 << (j - 1))][j - 1]
                );
            }
        }
    }

    int query(int l, int r) {

        int j = log[r - l + 1];

        return combine(
            st[l][j],
            st[r - (1 << j) + 1][j]
        );
    }
}

public class SparseTableRangeGcdAndOr46 {
    public static void main(String[] args) {

        int[] arr = {24, 36, 12, 6, 18, 9};

        // GCD Sparse Table
        SparseTable1 gcdTable = new SparseTable1(arr, "gcd");

        System.out.println("GCD (1-4): " +
            gcdTable.query(1, 4));

        // OR Sparse Table
        SparseTable1 orTable = new SparseTable1(arr, "or");

        System.out.println("OR (1-4): " +
            orTable.query(1, 4));

        // AND Sparse Table
        SparseTable1 andTable = new SparseTable1(arr, "and");

        System.out.println("AND (1-4): " +
            andTable.query(1, 4));
    }
}