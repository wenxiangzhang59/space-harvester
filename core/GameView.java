package core;

import javax.swing.JFrame;

public class GameView extends JFrame{
    private final GameModel model;

    public GameView(GameModel model) {
        this.model = model;
    }

    public void updateView() {
        System.out.println(model.getPlayer().getPosition());
    }
    
}
