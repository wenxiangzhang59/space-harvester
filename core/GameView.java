package core;

import javax.swing.JFrame;

import panels.GamePanel;

public class GameView extends JFrame{
    private final GameModel model;
    private final GamePanel gamePanel;

    public GameView(GameModel model) {
        this.model = model;
        this.gamePanel = new GamePanel(this.model);

        setTitle("Space Harvester");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        add(gamePanel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
        
    }

    public void updateView() {
        gamePanel.repaint();
    }
    
}
