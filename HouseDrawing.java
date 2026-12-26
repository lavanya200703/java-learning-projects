
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class HouseDrawing extends JPanel implements MouseListener, MouseMotionListener {

    ArrayList<Point> dots = new ArrayList<>();

    ArrayList<ArrayList<Point>> strokes = new ArrayList<>();

    ArrayList<Point> currentStroke;

    public HouseDrawing() {
        addMouseListener(this);
        addMouseMotionListener(this);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // House walls
        g.setColor(new Color(255, 218, 185));
        g.fillRect(150, 150, 200, 180);

        // Roof
        g.setColor(Color.RED);
        int x[] = {150, 250, 350};
        int y[] = {150, 50, 150};
        g.fillPolygon(x, y, 3);

        // Door
        g.setColor(new Color(139, 69, 19));
        g.fillRect(225, 250, 50, 80);

        // Windows
        g.setColor(new Color(0, 0, 128));
        g.fillRect(170, 190, 40, 40);
        g.fillRect(290, 190, 40, 40);

        // Mouse click dots
        g.setColor(Color.BLACK);

        for (Point p : dots) {
            g.fillOval(p.x, p.y, 8, 8);
        }

        // Draw separate freehand strokes
        g.setColor(Color.BLACK);

        for (ArrayList<Point> stroke : strokes) {

            for (int i = 1; i < stroke.size(); i++) {

                Point p1 = stroke.get(i - 1);
                Point p2 = stroke.get(i);

                g.drawLine(p1.x, p1.y, p2.x, p2.y);
            }
        }
    }

    // Start a new drawing
    public void mousePressed(MouseEvent e) {

        currentStroke = new ArrayList<>();
        currentStroke.add(e.getPoint());

        strokes.add(currentStroke);
    }

    // Continue drawing
    public void mouseDragged(MouseEvent e) {

        if (currentStroke != null) {
            currentStroke.add(e.getPoint());
            repaint();
        }
    }

    // Finish the current drawing
    public void mouseReleased(MouseEvent e) {
        currentStroke = null;
    }

    public void mouseClicked(MouseEvent e) {
        dots.add(e.getPoint());
        repaint();
    }

    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}
    public void mouseMoved(MouseEvent e) {}

    // Clear all drawings
    public void clearDrawing() {
        dots.clear();
        strokes.clear();
        currentStroke = null;
        repaint();
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("House Drawing Application");

        HouseDrawing panel = new HouseDrawing();

        JButton clearButton = new JButton("Clear");

        clearButton.addActionListener(e -> {
            panel.clearDrawing();
        });

        frame.setLayout(new BorderLayout());

        frame.add(panel, BorderLayout.CENTER);
        frame.add(clearButton, BorderLayout.SOUTH);

        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
