package panels;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.JPanel;

import Entities.Entity;
import core.GameModel;

public class GamePanel extends JPanel{
    private final GameModel model;

    public GamePanel(GameModel model) {
        this.model = model;
        setPreferredSize(new Dimension(model.getGrid().getGridSize() * 50, model.getGrid().getGridSize() * 50));

    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        //Draw grid lines
        int gridSize = model.getGrid().getGridSize();
        g.setColor(Color.LIGHT_GRAY);
        for (int i = 0; i <= gridSize; i++) {
            g.drawLine(i * 50, 0, i * 50, gridSize * 50);
            g.drawLine(0, i * 50, gridSize * 50, i * 50);
        }

        // Draw entities
        for (Entity entity : model.getGrid().getAllEntities()) {
            entity.render(g);
        }

    }
}
