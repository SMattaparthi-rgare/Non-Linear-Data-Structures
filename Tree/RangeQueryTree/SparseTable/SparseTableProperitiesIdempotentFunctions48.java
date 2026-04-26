class SparseTable5 {

    int[][] st;
    int[] log;
    int n;

    String type;

    SparseTable5(int[] arr, String type) {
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

    int operate(int a, int b) {

        switch (type) {
            case "min":
                return Math.min(a, b);

            case "max":
                return Math.max(a, b);

            case "and":
                return a & b;

            case "gcd":
                return gcd(a, b);

            default:
                return 0;
        }
    }

    int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }

    void build(int[] arr) {

        for (int i = 0; i < n; i++) {
            st[i][0] = arr[i];
        }

        for (int j = 1; (1 << j) <= n; j++) {
            for (int i = 0; i + (1 << j) <= n; i++) {

                st[i][j] = operate(
                    st[i][j - 1],
                    st[i + (1 << (j - 1))][j - 1]
                );
            }
        }
    }

    int query(int l, int r) {

        int j = log[r - l + 1];

        return operate(
            st[l][j],
            st[r - (1 << j) + 1][j]
        );
    }
}

public class SparseTableProperitiesIdempotentFunctions48 {
    public static void main(String[] args) {

        int[] arr = {5, 2, 8, 1, 3};

        SparseTable5 minTable = new SparseTable5(arr, "min");
        System.out.println("MIN (1-4): " +
            minTable.query(1, 4));

        SparseTable5 maxTable = new SparseTable5(arr, "max");
        System.out.println("MAX (0-3): " +
            maxTable.query(0, 3));

        SparseTable5 andTable = new SparseTable5(arr, "and");
        System.out.println("AND (0-2): " +
            andTable.query(0, 2));
    }
}