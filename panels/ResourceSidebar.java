package panels;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.JPanel;

public class ResourceSidebar extends JPanel {
    public ResourceSidebar() {
        setPreferredSize(new Dimension(200, 300)); // Sidebar width and height
        setBackground(Color.WHITE); // Background color
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw resources
        int y = 20; // Initial Y position
        drawResourceExample(g, new Color(128, 64, 0), "Ore", y);
        y += 50;
        drawResourceExample(g, Color.LIGHT_GRAY, "Metal", y);
        y += 50;
        drawResourceExample(g, Color.YELLOW, "Energy", y);
        y += 50;
        drawResourceExample(g, Color.BLUE, "Oxygen", y);
    }

    private void drawResourceExample(Graphics g, Color color, String name, int y) {
        g.setColor(color);
        g.fillRect(20, y, 30, 30); // Draw resource block
        g.setColor(Color.BLACK);
        g.drawRect(20, y, 30, 30); // Border for resource block

        g.drawString(name, 60, y + 20); // Draw resource name
    }
}
