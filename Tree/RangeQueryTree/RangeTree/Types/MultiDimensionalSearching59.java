package Tree.RangeQueryTree.RangeTree.Types;

import java.util.*;

class Point {
    int x, y;

    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

// Core idea: split by X, then filter by Y
class MultiDimRangeTree {

    List<Point> points;

    MultiDimRangeTree(List<Point> points) {
        this.points = points;
    }

    // 1D filter on X
    List<Point> filterX(int x1, int x2) {

        List<Point> result = new ArrayList<>();

        for (Point p : points) {
            if (p.x >= x1 && p.x <= x2)
                result.add(p);
        }

        return result;
    }

    // 2D query using filtered X
    int query(int x1, int x2, int y1, int y2) {

        List<Point> filtered = filterX(x1, x2);

        int count = 0;

        for (Point p : filtered) {
            if (p.y >= y1 && p.y <= y2)
                count++;
        }

        return count;
    }
}

public class MultiDimensionalSearching59 {
    public static void main(String[] args) {

        List<Point> points = Arrays.asList(
            new Point(2, 3),
            new Point(5, 4),
            new Point(7, 1),
            new Point(9, 6),
            new Point(4, 2)
        );

        MultiDimRangeTree tree = new MultiDimRangeTree(points);

        int result = tree.query(
            3, 8,   // x range
            1, 4    // y range
        );

        System.out.println("Points in range: " + result);
    }
}