package panels;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.JPanel;

public class ResourceSidebar extends JPanel {
    public ResourceSidebar() {
        setPreferredSize(new Dimension(200, 500)); // Sidebar width and increased height
        setBackground(Color.WHITE); // Background color
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw examples for resources, machines, market, and player
        int y = 20; // Initial Y position

        // Draw resource examples
        drawResourceExample(g, new Color(128, 64, 0), "Ore", y);
        y += 50;
        drawResourceExample(g, Color.LIGHT_GRAY, "Metal", y);
        y += 50;
        drawResourceExample(g, Color.YELLOW, "Energy", y);
        y += 50;
        drawResourceExample(g, Color.BLUE, "Oxygen", y);
        y += 50;

        // Draw market example
        drawMarketExample(g, "M", "Market", y);
        y += 50;

        // Draw machine examples
        drawMachineExample(g, Color.GREEN, "H", "Harvest Machine (Working)", y);
        y += 50;
        drawMachineExample(g, Color.RED, "H", "Harvest Machine (Broken)", y);
        y += 50;
        drawMachineExample(g, Color.GREEN, "F", "Factory Machine (Working)", y);
        y += 50;
        drawMachineExample(g, Color.RED, "F", "Factory Machine (Broken)", y);
        y += 50;

        // Draw player example
        drawPlayerExample(g, "", "Player", y);
    }

    private void drawResourceExample(Graphics g, Color color, String name, int y) {
        g.setColor(color);
        g.fillRect(20, y, 30, 30); // Draw resource block
        g.setColor(Color.BLACK);
        g.drawRect(20, y, 30, 30); // Border for resource block

        g.drawString(name, 60, y + 20); // Draw resource name
    }

    private void drawMarketExample(Graphics g, String letter, String label, int y) {
        g.setColor(Color.ORANGE);
        g.fillRect(20, y, 30, 30);
        g.setColor(Color.BLACK);
        g.drawRect(20, y, 30, 30);
        g.drawString(letter, 30, y + 20); // Draw market letter
        g.drawString(label, 60, y + 20); // Draw market label
    }

    private void drawMachineExample(Graphics g, Color color, String letter, String label, int y) {
        g.setColor(color);
        g.fillRect(20, y, 30, 30);
        g.setColor(Color.BLACK);
        g.drawRect(20, y, 30, 30);
        g.drawString(letter, 30, y + 20); // Draw machine letter
        g.drawString(label, 60, y + 20); // Draw machine label
    }

    private void drawPlayerExample(Graphics g, String letter, String label, int y) {
        g.setColor(Color.RED);
        g.fillOval(20, y, 30, 30); // Draw player circle
        g.setColor(Color.BLACK);
        g.drawOval(20, y, 30, 30); // Border for player circle
        g.drawString(letter, 30, y + 20); // Draw player letter
        g.drawString(label, 60, y + 20); // Draw player label
    }
}
