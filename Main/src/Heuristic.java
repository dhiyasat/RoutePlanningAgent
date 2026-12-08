public class Heuristic {

    // Euclidean distance: the straight-line distance between two points
    // sqrt((x1 - x2)^2 + (y1 - y2)^2)
    public static double euclidean(int x1, int y1, int x2, int y2) {
        int dx = x1 - x2;
        int dy = y1 - y2;
        return Math.sqrt(dx * dx + dy * dy);
    }

    // h(n): estimated distance from node n to the goal
    public static double h(Node n, Node goal) {
        return euclidean(n.getX(), n.getY(), goal.getX(), goal.getY());
    }
}