package panels;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.swing.JButton;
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

        // Add Save Button (top-left)
        JPanel topPanel = new JPanel(new BorderLayout());
        JButton saveButton = new JButton("Save");
        saveButton.setPreferredSize(new Dimension(80, 30)); // Set smaller size
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    model.saveGame("saved_game.dat");
                    System.out.println("Game saved successfully.");
                } catch (IOException ex) {
                    System.err.println("Failed to save the game: " + ex.getMessage());
                }
            }
        });

        topPanel.add(saveButton, BorderLayout.WEST);
        add(topPanel, BorderLayout.NORTH);
    }
}
