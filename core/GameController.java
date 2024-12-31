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
import Entities.machines.Machine;
import Entities.markets.Market;
import Entities.markets.MarketView;
import inventory.InventoryView;
import recipes.RecipeManager;

public class GameController {
    private final GameModel model;
    private final GameView view;
    private InventoryView inventoryView; // Tracks the inventory view

    public GameController(GameModel model, GameView view) {
        this.model = model;
        this.view = view;

        view.addKeyListener(new KeyHandler());
        view.setFocusable(true);
        view.requestFocusInWindow();

        setUpMachineTimer();
    }

    private void setUpMachineTimer() {
        Timer timer = new Timer(1000, e -> {
            for (Entity entity : model.getGrid().getAllEntities()) {
                if (entity instanceof Machine machine) {
                    machine.performAction();

                    if (machine.isFragile() && !machine.isBroken()) {
                        if (Math.random() < 0.001) {
                            machine.setBroken(true);
                            JOptionPane.showMessageDialog(view,
                                    "Machine at position" + machine.getPosition() + " is broken!");
                        }

                    }
                }
                view.updateView();
            }
        });

        timer.start();
    }

    class KeyHandler implements KeyListener {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_UP -> model.movePlayer(Direction.UP);
                case KeyEvent.VK_DOWN -> model.movePlayer(Direction.DOWN);
                case KeyEvent.VK_LEFT -> model.movePlayer(Direction.LEFT);
                case KeyEvent.VK_RIGHT -> model.movePlayer(Direction.RIGHT);
                case KeyEvent.VK_SPACE -> handleInteraction();
                case KeyEvent.VK_I -> toggleInventoryView();
                default -> {
                }
            }
            view.updateView();
        }

        /**
         * Toggles the inventory view when 'I' is pressed.
         */

        // TODO
        private void toggleInventoryView() {
            if (inventoryView == null || !inventoryView.isVisible()) {
                // Open inventory view
                inventoryView = new InventoryView(model.getPlayer().getInventory(), RecipeManager.createRecipes());
            } else {
                // Close inventory view
                inventoryView.dispose();
                inventoryView = null;
            }
        }

        /**
         * Handles interaction with the entity in front of the player.
         */
        private void handleInteraction() {
            Entity entity = model.getEntityInDirection();

            if (entity instanceof Resource resource) {
                if (resource instanceof LaboriousResource laboriousResource) {
                    handleLaboriousResource(laboriousResource);
                } else if (resource instanceof TimedResource timedResource) {
                    handleTimedResource(timedResource);
                }
            } else if (entity instanceof Market market) {
                new MarketView(market, model.getPlayer().getInventory());
            } else {
                JOptionPane.showMessageDialog(view, "No interactable entity ahead!");
            }
        }

        /**
         * Handles the collection of a LaboriousResource.
         */
        private void handleLaboriousResource(LaboriousResource resource) {
            if (!resource.isAvailable()) {
                JOptionPane.showMessageDialog(view, "Resource is cooling down!");
                return;
            }

            model.getPlayer().setBlocked(true);
            resource.startCollection();

            Timer timer = new Timer(30, e -> {
                resource.incrementProgress();
                if (resource.getProgress() >= resource.getCollectionTime()) {
                    ((Timer) e.getSource()).stop();

                    model.getPlayer().getInventory().addResource(resource.getInventoryName(), 1);
                    JOptionPane.showMessageDialog(view, "Collected: " + resource.getInventoryName());
                    resource.collect();
                    resource.stopCollection();
                    model.getPlayer().setBlocked(false);
                    view.updateView();
                } else {
                    view.updateView();
                }
            });

            timer.start();
        }

        /**
         * Handles the collection of a TimedResource.
         */
        private void handleTimedResource(TimedResource resource) {
            // Check if the resource is in cooldown
            if (!resource.isAvailable()) {
                JOptionPane.showMessageDialog(view, "Resource is cooling down! " +
                        "Wait " + (resource.getRemainingCooldown() / 1000) + " seconds.");
                return;
            }

            // Check if the resource is ready to collect
            if (resource.isReadyToCollect()) {
                resource.collect();
                model.getPlayer().getInventory().addResource(resource.getInventoryName(), 1);
                JOptionPane.showMessageDialog(view, "Collected: " + resource.getInventoryName());
                view.updateView();
                return;
            }

            // Start the collection process
            resource.startCollection();

            // Progress bar timer
            Timer timer = new Timer(30, e -> {
                resource.incrementProgress();
                if (resource.getProgress() >= resource.getCollectionTime()) {
                    ((Timer) e.getSource()).stop();

                    // Mark resource ready to collect
                    resource.stopCollection();
                    resource.markReadyToCollect();
                    JOptionPane.showMessageDialog(view, "Resource is ready to collect!");
                    view.updateView();
                } else {
                    view.updateView();
                }
            });

            timer.start();
        }

        @Override
        public void keyTyped(KeyEvent e) {
        }

        @Override
        public void keyReleased(KeyEvent e) {
        }
    }
}
