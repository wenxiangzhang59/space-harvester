package panels;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

import javax.swing.JPanel;

import Entities.Entity;
import core.GameModel;
import core.GlobalSetting;

public class GamePanel extends JPanel {
    private final GameModel model;
    private Image backgroundImage; // Add a field for the background image

    public GamePanel(GameModel model) {
        this.model = model;
        setPreferredSize(new Dimension(model.getGrid().getGridSize() * 50, model.getGrid().getGridSize() * 50));
        loadBackgroundImage(); // Load the background image during initialization
    }

    private void loadBackgroundImage() {
        try {
            // Replace with the path to your background image
            backgroundImage = ImageIO.read(new File("src\\main\\resources\\GamePanel.jpg"));
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Failed to load background image.");
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw the background image if it exists
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }

        // Draw grid lines if enabled
        if (GlobalSetting.isShowGrid()) {
            int gridSize = model.getGrid().getGridSize();
            g.setColor(new Color(200, 200, 200, 128)); // Use semi-transparent light gray for grid lines
            for (int i = 0; i <= gridSize; i++) {
                g.drawLine(i * 50, 0, i * 50, gridSize * 50);
                g.drawLine(0, i * 50, gridSize * 50, i * 50);
            }
        }

        // Draw entities
        for (Entity entity : model.getGrid().getAllEntities()) {
            entity.render(g);
        }
    }
}
