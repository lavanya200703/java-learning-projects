import java.awt.Graphics;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class DrawSquare extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawLine(100, 100, 200, 100); // top
        g.drawLine(200, 100, 200, 200); // right
        g.drawLine(200, 200, 100, 200); // bottom
        g.drawLine(100, 200, 100, 100); // left
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("My first drawing");
        frame.add(new DrawSquare());
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
