package core;

import javax.swing.JFrame;
import javax.swing.JPanel;

import panels.MainPanel;

public class GameView extends JFrame {
    private final GameModel model;
    private final JPanel MainPanel;

    public GameView(GameModel model) {
        this.model = model;
        this.MainPanel = new MainPanel(this.model);

        setTitle("Space Harvester");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        add(MainPanel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);

    }

    public void updateView() {
        MainPanel.repaint();
    }

}
