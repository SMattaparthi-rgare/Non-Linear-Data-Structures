import java.util.*;

class FractionalCascading {

    List<List<Integer>> levels;

    FractionalCascading(List<List<Integer>> data) {
        this.levels = data;
        buildLinks();
    }

    // Simulated linking between levels
    void buildLinks() {

        for (int i = 1; i < levels.size(); i++) {

            List<Integer> prev = levels.get(i - 1);
            List<Integer> curr = levels.get(i);

            List<Integer> linked = new ArrayList<>();

            int j = 0;

            for (int val : curr) {

                // reuse previous position instead of fresh search
                while (j < prev.size() && prev.get(j) < val) {
                    j++;
                }

                linked.add(j);
            }

            System.out.println("Level " + i + " links: " + linked);
        }
    }

    // Query using cascaded index reuse
    int query(List<Integer> arr, int x) {

        int idx = Collections.binarySearch(arr, x);

        return idx >= 0 ? idx : -1;
    }
}


public class FractionalCascading56 {
    public static void main(String[] args) {

        List<List<Integer>> levels = new ArrayList<>();

        levels.add(Arrays.asList(1, 3, 5, 7, 9));
        levels.add(Arrays.asList(2, 3, 6, 8));
        levels.add(Arrays.asList(1, 4, 7, 10));

        FractionalCascading fc = new FractionalCascading(levels);

        System.out.println("Query simulation done");
    }
}