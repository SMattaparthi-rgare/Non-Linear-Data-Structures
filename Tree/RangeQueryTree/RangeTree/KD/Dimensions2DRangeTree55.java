import java.util.*;

class Point {
    int x, y;

    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

class KDNode {
    Point point;
    KDNode left, right;

    KDNode(Point p) {
        this.point = p;
    }
}

class KDTree {

    KDNode root;

    // Build KD Tree
    KDNode build(List<Point> points, int depth) {

        if (points.size() == 0) return null;

        int axis = depth % 2; // 0 = x, 1 = y

        points.sort((a, b) ->
            axis == 0 ? a.x - b.x : a.y - b.y
        );

        int mid = points.size() / 2;

        KDNode node = new KDNode(points.get(mid));

        node.left = build(points.subList(0, mid), depth + 1);
        node.right = build(points.subList(mid + 1, points.size()), depth + 1);

        return node;
    }

    // Range Query
    int rangeQuery(KDNode node, int x1, int x2, int y1, int y2, int depth) {

        if (node == null) return 0;

        int x = node.point.x;
        int y = node.point.y;

        int count = 0;

        // check if inside range
        if (x >= x1 && x <= x2 && y >= y1 && y <= y2)
            count++;

        int axis = depth % 2;

        // decide which subtree to explore
        if (axis == 0) {
            if (x1 <= x)
                count += rangeQuery(node.left, x1, x2, y1, y2, depth + 1);
            if (x2 >= x)
                count += rangeQuery(node.right, x1, x2, y1, y2, depth + 1);
        } else {
            if (y1 <= y)
                count += rangeQuery(node.left, x1, x2, y1, y2, depth + 1);
            if (y2 >= y)
                count += rangeQuery(node.right, x1, x2, y1, y2, depth + 1);
        }

        return count;
    }
}

public class Dimensions2DRangeTree55 {
    public static void main(String[] args) {

        List<Point> points = Arrays.asList(
            new Point(2, 3),
            new Point(5, 4),
            new Point(9, 6),
            new Point(4, 7),
            new Point(8, 1),
            new Point(7, 2)
        );

        KDTree tree = new KDTree();

        tree.root = tree.build(points, 0);

        int result = tree.rangeQuery(
            tree.root,
            3, 8,   // x range
            2, 6,   // y range
            0
        );

        System.out.println("Points in range: " + result);
    }
}