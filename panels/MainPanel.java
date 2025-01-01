package panels;

import java.awt.BorderLayout;

import javax.swing.JPanel;

import core.GameModel;

public class MainPanel extends JPanel {
    public MainPanel(GameModel model) {
        setLayout(new BorderLayout());

        // Add GamePanel (center)
        GamePanel gamePanel = new GamePanel(model);
        add(gamePanel, BorderLayout.CENTER);

        // Add ResourceSidebar (right)
        ResourceSidebar resourceSidebar = new ResourceSidebar();
        add(resourceSidebar, BorderLayout.EAST);
    }
}
