package core;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JOptionPane;
import javax.swing.Timer;

import Entities.Entity;
import Entities.Resource;
import Entities.Entity.Direction;
import Entities.Resources.LaboriousResource;
import Entities.Resources.TimedResource;
import inventory.InventoryView;

public class GameController {
    private final GameModel model;
    private final GameView view;
    private InventoryView inventoryView; //Tracks the inventory view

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
                case KeyEvent.VK_I:
                    toggleInventoryView();
                    break;
                default:
                    break;
            }
            view.updateView();

        }


        //TODO: Fix the problem of not being able to close the inventory with I
        private void toggleInventoryView() {
            if (inventoryView == null || !inventoryView.isVisible()) {
                // Open inventory view
                inventoryView = new InventoryView(model.getPlayer().getInventory());
            } else {
                // Close inventory view
                inventoryView.setVisible(false);
                inventoryView.dispose();
                inventoryView = null; 
            }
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

        private void handleLaboriousResource(LaboriousResource resource){
            if (!resource.isAvailable()) {
                JOptionPane.showMessageDialog(view, "Resource us cooling down");
                return;
            }

            model.getPlayer().setBlocked(true);
            resource.startCollection();

            Timer timer = new Timer(30, e -> {
                resource.incrementProgress();
                if (resource.getProgress() >= 100) {
                    ((Timer) e.getSource()).stop();
                    resource.collect();
                    model.getPlayer().setBlocked(false);
                    resource.stopCollection();
                    view.updateView();
                } else {
                    view.updateView();
                }
            });

            timer.start();

        }

        private void handleTimedResource(TimedResource resource){
            if (!resource.isAvailable()) {
                JOptionPane.showMessageDialog(view, "Resource us cooling down");
                return;
            } else if (resource.isReadyToCollect()) {
                resource.collect();
                JOptionPane.showMessageDialog(view, "Resource collected! Cooling down...");
                view.updateView();
                return;
            }

            resource.startCollection();

            Timer timer = new Timer(30, e -> {
                resource.incrementProgress();
                if (resource.getProgress() >= 100) {
                    ((Timer) e.getSource()).stop();
                    resource.stopCollection();
                    resource.markReadyToCollect();
                    view.updateView();
                } else {
                    view.updateView();
                }
            });
            timer.start();
        }
        
        @Override
        public void keyTyped(KeyEvent e) {}

        @Override
        public void keyReleased(KeyEvent e) {}
    }
}
