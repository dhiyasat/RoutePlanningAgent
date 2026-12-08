import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.*;

public class RouteVisualizer extends JFrame {
    private final Graph graph;
    private final MapPanel mapPanel;
    private final JComboBox<String> startBox;
    private final JComboBox<String> goalBox;
    private final JComboBox<String> algorithmBox;
    private final JLabel status = new JLabel("Choose a start, destination, and algorithm.");

    public RouteVisualizer(Graph graph) {
        super("Ontario Tech Route Planning Agent");
        this.graph = graph;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        String[] names = graph.getNodes().stream().map(Node::getName).toArray(String[]::new);
        startBox = new JComboBox<>(names);
        goalBox = new JComboBox<>(names);
        algorithmBox = new JComboBox<>(new String[]{"Uniform Cost Search", "Greedy Best-First Search", "A* Search"});
        startBox.setSelectedItem(graph.getCurrentNode().getName());
        goalBox.setSelectedItem(graph.getGoalNode().getName());

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        controls.add(new JLabel("Start:"));
        controls.add(startBox);
        controls.add(new JLabel("Destination:"));
        controls.add(goalBox);
        controls.add(new JLabel("Algorithm:"));
        controls.add(algorithmBox);
        JButton findButton = new JButton("Find Route");
        findButton.addActionListener(e -> findAndDisplayRoute());
        controls.add(findButton);
        add(controls, BorderLayout.NORTH);

        mapPanel = new MapPanel(graph);
        add(mapPanel, BorderLayout.CENTER);
        status.setBorder(BorderFactory.createEmptyBorder(5, 12, 8, 12));
        add(status, BorderLayout.SOUTH);

        setMinimumSize(new Dimension(1050, 800));
        setSize(1250, 950);
        setLocationRelativeTo(null);
        findAndDisplayRoute();
    }

    private void findAndDisplayRoute() {
        Node start = graph.findNode((String) startBox.getSelectedItem());
        Node goal = graph.findNode((String) goalBox.getSelectedItem());
        String algorithm = (String) algorithmBox.getSelectedItem();
        SearchResult result = Search.run(graph, start, goal, algorithm);
        mapPanel.setResult(start, goal, result);
        if (result.path.isEmpty()) {
            status.setText("No route found.");
        } else {
            status.setText(String.format("%s  |  Total cost: %d  |  Nodes in route: %d  |  Expanded: %d",
                    algorithm, result.cost, result.path.size(), result.expanded.size()));
        }
    }

    private static class SearchResult {
        final java.util.List<Node> path;
        final java.util.List<Node> expanded;
        final int cost;
        SearchResult(java.util.List<Node> path, java.util.List<Node> expanded, int cost) {
            this.path = path; this.expanded = expanded; this.cost = cost;
        }
    }

    /** Search logic kept inside the visualizer so the original search classes stay untouched. */
    private static class Search {
        static SearchResult run(Graph graph, Node start, Node goal, String algorithm) {
            Map<Node, Integer> cost = new HashMap<>();
            Map<Node, Node> parent = new HashMap<>();
            Set<Node> closed = new HashSet<>();
            java.util.List<Node> expanded = new ArrayList<>();
            java.util.List<Node> open = new ArrayList<>();
            cost.put(start, 0);
            open.add(start);

            while (!open.isEmpty()) {
                Node best = open.get(0);
                for (Node candidate : open) {
                    if (score(candidate, goal, cost, algorithm) < score(best, goal, cost, algorithm)) best = candidate;
                }
                open.remove(best);
                if (!closed.add(best)) continue;
                expanded.add(best);
                if (best == goal) {
                    LinkedList<Node> path = new LinkedList<>();
                    for (Node step = goal; step != null; step = parent.get(step)) path.addFirst(step);
                    return new SearchResult(path, expanded, cost.get(goal));
                }
                for (int i = 0; i < best.getEdgeList().size(); i++) {
                    Node next = best.getEdge(i);
                    int newCost = cost.get(best) + best.getWeight(i);
                    if (algorithm.equals("Greedy Best-First Search")) {
                        if (closed.contains(next) || open.contains(next)) continue;
                        cost.put(next, newCost);
                        parent.put(next, best);
                        open.add(next);
                    } else if (!cost.containsKey(next) || newCost < cost.get(next)) {
                        cost.put(next, newCost);
                        parent.put(next, best);
                        closed.remove(next);
                        if (!open.contains(next)) open.add(next);
                    }
                }
            }
            return new SearchResult(Collections.emptyList(), expanded, -1);
        }

        private static int score(Node node, Node goal, Map<Node, Integer> cost, String algorithm) {
            double h = Heuristic.h(node, goal);
            if (algorithm.equals("Greedy Best-First Search")) return (int) h;
            if (algorithm.equals("A* Search")) return (int) (cost.get(node) + h);
            return cost.get(node); // Uniform Cost Search
        }
    }

    private static class MapPanel extends JPanel {
        private final Graph graph;
        private BufferedImage background;
        private Node start, goal;
        private SearchResult result = new SearchResult(Collections.emptyList(), Collections.emptyList(), -1);

        MapPanel(Graph graph) {
            this.graph = graph;
            setBackground(new Color(235, 239, 243));
            try {
                // Keep campus-map.png beside this Java file in Main/src.
                File imageFile = new File("Main/src/campus-map.png");
                if (!imageFile.exists()) imageFile = new File("campus-map.png");
                background = javax.imageio.ImageIO.read(imageFile);
            } catch (Exception ex) {
                System.err.println("Could not load campus-map.png: " + ex.getMessage());
            }
        }

        void setResult(Node start, Node goal, SearchResult result) {
            this.start = start; this.goal = goal; this.result = result; repaint();
        }

        @Override protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int margin = 18;
            int drawW = getWidth() - margin * 2;
            int drawH = getHeight() - margin * 2;
            if (background != null) {
                double scale = Math.min((double) drawW / background.getWidth(), (double) drawH / background.getHeight());
                int w = (int)(background.getWidth() * scale), h = (int)(background.getHeight() * scale);
                int x = (getWidth() - w) / 2, y = (getHeight() - h) / 2;
                g.drawImage(background, x, y, w, h, null);
                // Coordinates below use the graph's x/y values mapped onto the map area.
                // The map is kept intact; markers and paths are an overlay only.
                drawGraphOverlay(g, x, y, w, h);
            } else {
                drawGraphOverlay(g, margin, margin, drawW, drawH);
            }
            g.dispose();
        }

        private Point2D pointFor(Node n, int x, int y, int w, int h) {
            // Graph coordinate range from the supplied Graph.java: x=0..16, y=3..35.
            double px = x + 0.08 * w + (n.getX() / 16.0) * 0.84 * w;
            double py = y + 0.10 * h + ((35.0 - n.getY()) / 32.0) * 0.80 * h;
            return new Point2D.Double(px, py);
        }

        private void drawGraphOverlay(Graphics2D g, int x, int y, int w, int h) {
            // Draw graph connections first.
            g.setStroke(new BasicStroke(2.0f));
            g.setColor(new Color(30, 90, 160, 145));
            Set<String> drawn = new HashSet<>();
            for (Node node : graph.getNodes()) {
                Point2D a = pointFor(node, x, y, w, h);
                for (Node neighbor : node.getEdgeList()) {
                    String key = System.identityHashCode(node) < System.identityHashCode(neighbor)
                            ? System.identityHashCode(node) + "-" + System.identityHashCode(neighbor)
                            : System.identityHashCode(neighbor) + "-" + System.identityHashCode(node);
                    if (drawn.add(key)) {
                        Point2D b = pointFor(neighbor, x, y, w, h);
                        g.draw(new Line2D.Double(a, b));
                    }
                }
            }

            // Highlight expanded nodes lightly.
            g.setColor(new Color(255, 170, 0, 95));
            for (Node n : result.expanded) {
                Point2D p = pointFor(n, x, y, w, h);
                g.fill(new Ellipse2D.Double(p.getX()-7, p.getY()-7, 14, 14));
            }

            // Highlight final route.
            if (!result.path.isEmpty()) {
                g.setColor(new Color(220, 35, 45, 225));
                g.setStroke(new BasicStroke(5.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                for (int i = 0; i < result.path.size() - 1; i++) {
                    Point2D a = pointFor(result.path.get(i), x, y, w, h);
                    Point2D b = pointFor(result.path.get(i+1), x, y, w, h);
                    g.draw(new Line2D.Double(a, b));
                }
            }

            // Draw all nodes and short labels.
            for (Node n : graph.getNodes()) {
                Point2D p = pointFor(n, x, y, w, h);
                g.setColor(Color.WHITE);
                g.fill(new Ellipse2D.Double(p.getX()-5, p.getY()-5, 10, 10));
                g.setColor(new Color(25, 65, 105));
                g.setStroke(new BasicStroke(1.8f));
                g.draw(new Ellipse2D.Double(p.getX()-5, p.getY()-5, 10, 10));
                g.setFont(new Font("SansSerif", Font.PLAIN, 10));
                g.drawString(shortName(n.getName()), (float)p.getX()+7, (float)p.getY()-5);
            }
            drawSpecialNode(g, start, x, y, w, h, new Color(20, 155, 75), "START");
            drawSpecialNode(g, goal, x, y, w, h, new Color(185, 35, 45), "GOAL");

            // Legend
            int lx = x + 14, ly = y + h - 20;
            g.setFont(new Font("SansSerif", Font.BOLD, 12));
            g.setColor(new Color(20, 155, 75)); g.fillOval(lx, ly-9, 12, 12);
            g.setColor(Color.BLACK); g.drawString("Start", lx+17, ly+1);
            g.setColor(new Color(185, 35, 45)); g.fillOval(lx+75, ly-9, 12, 12);
            g.setColor(Color.BLACK); g.drawString("Destination / Route", lx+92, ly+1);
            g.setColor(new Color(255, 170, 0)); g.fillOval(lx+235, ly-9, 12, 12);
            g.setColor(Color.BLACK); g.drawString("Expanded nodes", lx+252, ly+1);
        }

        private void drawSpecialNode(Graphics2D g, Node n, int x, int y, int w, int h, Color color, String label) {
            if (n == null) return;
            Point2D p = pointFor(n, x, y, w, h);
            g.setColor(color);
            g.fill(new Ellipse2D.Double(p.getX()-9, p.getY()-9, 18, 18));
            g.setColor(Color.WHITE);
            g.setStroke(new BasicStroke(2));
            g.draw(new Ellipse2D.Double(p.getX()-9, p.getY()-9, 18, 18));
            g.setFont(new Font("SansSerif", Font.BOLD, 12));
            g.drawString(label, (float)p.getX()+11, (float)p.getY()+4);
        }

        private String shortName(String name) {
            if (name.equals("Campus Recreation and Wellness Centre")) return "CRWC";
            if (name.equals("Business and IT Building")) return "BIT";
            if (name.equals("Software Informatics and Research Centre")) return "SIRC";
            if (name.equals("Energy Research Centre")) return "ERC";
            if (name.equals("Shawenjigewining Hall")) return "SHA";
            if (name.equals("West Village Residence Building 1")) return "WV1";
            if (name.equals("West Village Residence Building 2")) return "WV2";
            if (name.equals("Founders 1 Parking Lot")) return "F1";
            if (name.equals("Founders 2 Parking Lot")) return "F2";
            if (name.equals("Founders 3 Parking Lot")) return "F3";
            if (name.equals("Founders 4 Parking Lot")) return "F4";
            if (name.equals("Conlin @ Founders Bus Stop")) return "BS1";
            if (name.equals("Commencement 3 Parking Lot")) return "C3";
            if (name.equals("Campus Ice Centre")) return "CIC";
            return name.length() > 9 ? name.substring(0, 8) : name;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RouteVisualizer(new Graph()).setVisible(true));
    }
}
