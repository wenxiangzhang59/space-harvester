package core;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JOptionPane;

import Entities.Entity;
import Entities.Resource;
import Entities.Entity.Direction;
import Entities.Resources.LaboriousResource;
import Entities.Resources.TimedResource;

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
            Entity entity = model.getEntityInDirection();
            
            if (entity instanceof Resource resource) {
                if (resource instanceof LaboriousResource) {
                    handleLaboriousResource((LaboriousResource) resource);
                } else if (resource instanceof TimedResource) {
                    handleTimedResource((TimedResource) resource);
                }
            } else {
                JOptionPane.showMessageDialog(view, "No interactable entity ahead!");
            }
        }

        private void handleLaboriousResource(LaboriousResource resource){}
        private void handleTimedResource(TimedResource resource){}
        
        @Override
        public void keyTyped(KeyEvent e) {
            //throw new UnsupportedOperationException("Unimplemented method 'keyTyped'");
        }

        @Override
        public void keyReleased(KeyEvent e) {
            //throw new UnsupportedOperationException("Unimplemented method 'keyReleased'");
        }
    }
}
