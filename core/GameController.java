package core;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import Entities.Entity.Direction;

public class GameController {
    private final GameModel model;
    private final GameView view;

    public GameController(GameModel model, GameView view) {
        this.model = model;
        this.view = view;

        view.addKeyListener(new KeyHandler());
        view.setFocusable(true);
        view.requestFocusInWindow();
    }
    
    class KeyHandler implements KeyListener {
         public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_UP:
                    System.out.println("UP*");
                    model.movePlayer(Direction.UP);
                    break;
                case KeyEvent.VK_DOWN:
                    model.movePlayer(Direction.DOWN);
                    break;
                case KeyEvent.VK_LEFT:
                    model.movePlayer(Direction.LEFT);
                    break;
                case KeyEvent.VK_RIGHT:
                    model.movePlayer(Direction.RIGHT);
                    break;
                case KeyEvent.VK_SPACE:
                    handleInteraction();
                    break;
                default:
                    break;
            }
            view.updateView();

        }

        private void handleInteraction() {
            //TODO
            throw new UnsupportedOperationException("Unimplemented method handleInteraction");
        }

        
        @Override
        public void keyTyped(KeyEvent e) {
            // Method not implemented yet
            throw new UnsupportedOperationException("Unimplemented method 'keyTyped'");
        }

        @Override
        public void keyReleased(KeyEvent e) {
            // Method not implemented yet
            throw new UnsupportedOperationException("Unimplemented method 'keyReleased'");
        }
    }
}
