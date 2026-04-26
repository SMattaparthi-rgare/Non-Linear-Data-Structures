import java.util.*;

class Point {
    int x, y;

    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

// Node of 2D Range Tree
class Node {
    Point point;
    Node left, right;

    Node(Point point) {
        this.point = point;
    }
}

class RangeTree2D {

    List<Point> points;
    Node root;

    RangeTree2D(List<Point> points) {
        this.points = new ArrayList<>(points);

        // Sort points by x-coordinate
        this.points.sort(Comparator.comparingInt(p -> p.x));

        root = build(0, this.points.size() - 1);
    }

    // Build tree using x-coordinate
    Node build(int l, int r) {
        if (l > r)
            return null;

        int mid = (l + r) / 2;

        Node node = new Node(points.get(mid));

        node.left = build(l, mid - 1);
        node.right = build(mid + 1, r);

        return node;
    }

    // Query points inside rectangle
    int query(Node node, int x1, int x2, int y1, int y2) {

        if (node == null)
            return 0;

        int count = 0;

        // Check current node point
        if (node.point.x >= x1 && node.point.x <= x2 &&
            node.point.y >= y1 && node.point.y <= y2) {
            count = 1;
        }

        return count
                + query(node.left, x1, x2, y1, y2)
                + query(node.right, x1, x2, y1, y2);
    }
}

public class Dimensions2DRangeTree54 {
    public static void main(String[] args) {

        List<Point> points = Arrays.asList(
                new Point(1, 2),
                new Point(3, 5),
                new Point(4, 7),
                new Point(6, 1),
                new Point(5, 4)
        );

        RangeTree2D tree = new RangeTree2D(points);

        int result = tree.query(
                tree.root,
                2, 5,   // x range
                2, 6    // y range
        );

        System.out.println("Points in rectangle: " + result);
    }
}