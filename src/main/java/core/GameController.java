package core;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.awt.Point;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;

import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPopupMenu;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

import java.awt.event.MouseEvent;

import Entities.Entity;
import Entities.Resource;
import Entities.Entity.Direction;
import Entities.Resources.LaboriousResource;
import Entities.Resources.TimedResource;
import Entities.machines.FactoryMachine;
import Entities.machines.FactoryMachineView;
import Entities.machines.HarvestMachine;
import Entities.machines.HarvestMachineInventoryView;
import Entities.machines.Machine;
import Entities.markets.Market;
import Entities.markets.MarketView;
import inventory.InventoryView;
import recipes.Recipe;
import recipes.RecipeManager;

public class GameController {
    private final GameModel model;
    private final GameView view;
    private InventoryView inventoryView; // Tracks the inventory view

    public GameController(GameModel model, GameView view) {
        this.model = model;
        this.view = view;

        view.addMouseListener(new MouseHandler());
        view.addKeyListener(new KeyHandler());
        view.setFocusable(true);
        view.requestFocusInWindow();

        setUpMachineTimer();
    }

    private void setUpMachineTimer() {
        Timer timer = new Timer(1000, e -> {
            for (Entity entity : model.getGrid().getAllEntities()) {
                if (entity instanceof Machine) {
                    Machine machine = (Machine) entity;
                    machine.performAction();

                    if (machine.isFragile() && !machine.isBroken()) {
                        if (Math.random() < 0.05) {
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
                case KeyEvent.VK_P:
                    handlePlaceMachine();
                    break;
                default:
                    break;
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
                inventoryView = new InventoryView(model.getPlayer().getInventory(),
                        RecipeManager.getAvailableRecipes());
            } else {
                // Close inventory view
                inventoryView.dispose();
                inventoryView = null;
            }
        }

        private void handlePlaceMachine() {
            List<Machine> machines = model.getPlayer().getInventory().getMachines();
            if (machines.isEmpty()) {
                JOptionPane.showMessageDialog(view, "No machines in inventory!");
                return;
            }

            // Prompt player to select a machine to place
            Machine selectedMachine = (Machine) JOptionPane.showInputDialog(
                    view,
                    "Select a machine to place:",
                    "Place Machine",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    machines.toArray(),
                    null);

            if (selectedMachine == null) {
                return; // Player cancelled
            }

            // Calculate target position as a new Point
            Point targetPosition = new Point(model.getPlayer().getPosition()); // Clone player's position
            targetPosition.translate(
                    model.getPlayer().getDirection().getOffset().x,
                    model.getPlayer().getDirection().getOffset().y);

            // Ensure the target position is valid and does not overlap the player
            if (model.getGrid().getEntityAt(targetPosition) == null &&
                    !targetPosition.equals(model.getPlayer().getPosition())) {

                // Handle resource selection if the machine is a HarvestMachine
                if (selectedMachine instanceof HarvestMachine) {
                    HarvestMachine harvestMachine = (HarvestMachine) selectedMachine;
                    Point selectedResource = selectTargetResource(harvestMachine, targetPosition);
                    if (selectedResource == null) {
                        return; // Cancel machine placement if no resource is selected
                    }
                    harvestMachine.setTargetResourcePosition(selectedResource);
                }

                // Handle FactoryMachine logic
                if (selectedMachine instanceof FactoryMachine) {
                    FactoryMachine factoryMachine = (FactoryMachine) selectedMachine;
                    Recipe selectedRecipe = selectRecipe();
                    if (selectedRecipe == null) {
                        return; // Player cancelled recipe selection
                    }
                    factoryMachine.setSelectedRecipe(selectedRecipe);
                }

                // Place the machine on the grid
                selectedMachine.setModel(model);
                selectedMachine.setPosition(targetPosition);

                model.getGrid().addEntity(selectedMachine);
                model.getPlayer().getInventory().getMachines().remove(selectedMachine);

                view.updateView();
                JOptionPane.showMessageDialog(view, "Machine placed successfully!");
            } else {
                JOptionPane.showMessageDialog(view, "Cannot place machine here!");
            }
        }

        private Recipe selectRecipe() {
            return (Recipe) JOptionPane.showInputDialog(
                    view,
                    "Select a recipe for the FactoryMachine:",
                    "Factory Machine Recipe",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    RecipeManager.getAvailableRecipes().toArray(),
                    null);
        }

        /**
         * Prompts the player to select a resource near the given position for the
         * machine to target.
         *
         * @param machine        The machine that will target the resource.
         * @param targetPosition The position where the machine will be placed.
         * @return The selected resource position, or null if no resource is selected or
         *         available.
         */
        private Point selectTargetResource(HarvestMachine machine, Point targetPosition) {
            List<Point> nearbyResources = model.getGrid().getNearbyResources(targetPosition);
            if (nearbyResources.isEmpty()) {
                JOptionPane.showMessageDialog(view, "No resources nearby for this machine to harvest!");
                return null; // No resources available
            }

            Point selectedResource = (Point) JOptionPane.showInputDialog(
                    view,
                    "Select a resource for this machine to harvest:",
                    "Select Resource",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    nearbyResources.toArray(),
                    null);

            if (selectedResource != null) {
                JOptionPane.showMessageDialog(view, "Machine will target resource at: " + selectedResource);
            } else {
                JOptionPane.showMessageDialog(view, "Resource selection cancelled!");
            }

            return selectedResource;
        }

        /**
         * Handles interaction with the entity in front of the player.
         */
        private void handleInteraction() {
            Entity entity = model.getEntityInDirection();

            if (entity instanceof Resource) {
                Resource resource = (Resource) entity;
                if (resource instanceof LaboriousResource) {
                    LaboriousResource laboriousResource = (LaboriousResource) resource;
                    handleLaboriousResource(laboriousResource);
                } else if (resource instanceof TimedResource) {
                    TimedResource timedResource = (TimedResource) resource;
                    handleTimedResource(timedResource);
                }
            } else if (entity instanceof Market) {
                Market market = (Market) entity;
                new MarketView(market, model.getPlayer().getInventory());
            } else if (entity instanceof Machine) {
                Machine machine = (Machine) entity;
                if (machine.isBroken()) {
                    machine.setBroken(false);
                    JOptionPane.showMessageDialog(view, "Machine is Fixed!");
                    return;
                }

                if (machine instanceof HarvestMachine) {
                    HarvestMachine harvestMachine = (HarvestMachine) machine;
                    new HarvestMachineInventoryView(harvestMachine);
                } else if (machine instanceof FactoryMachine) {
                    FactoryMachine factoryMachine = (FactoryMachine) machine;
                    new FactoryMachineView(factoryMachine);

                }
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

    class MouseHandler extends MouseAdapter {
        @Override
        public void mouseClicked(MouseEvent e) {
            // Check if right mouse button is clicked
            if (SwingUtilities.isRightMouseButton(e)) {
                showContextMenu(e.getX(), e.getY());
            } else {
                int gridSize = model.getGrid().getGridSize();
                int cellSize = 50;

                int clickedX = e.getX() / cellSize;
                int clickedY = e.getY() / cellSize;

                if (clickedX >= 0 && clickedX < gridSize && clickedY >= 0 && clickedY < gridSize) {
                    Point target = new Point(clickedX, clickedY);
                    if (model.getGrid().getEntityAt(target) == null) {
                        findAndMovePlayerToTarget(target);
                    }
                }
            }
        }

        private void showContextMenu(int x, int y) {
            JPopupMenu contextMenu = new JPopupMenu();

            // Option to place a machine
            JMenuItem placeMachineItem = new JMenuItem("Place Machine");
            KeyHandler keyHandler = new KeyHandler();
            placeMachineItem.addActionListener(e -> keyHandler.handlePlaceMachine());

            // Option to open inventory
            JMenuItem openInventoryItem = new JMenuItem("Open Inventory");
            openInventoryItem.addActionListener(e -> keyHandler.toggleInventoryView());

            // Add options to the context menu
            contextMenu.add(placeMachineItem);
            contextMenu.add(openInventoryItem);

            // Show the context menu at the mouse position
            contextMenu.show(view, x, y);
        }

        private void findAndMovePlayerToTarget(Point target) {
            Point start = model.getPlayer().getPosition();
            Queue<Point> queue = new LinkedList<>();
            Set<Point> visited = new HashSet<>();
            Map<Point, Point> cameFrom = new HashMap<>();

            queue.add(start);
            visited.add(start);

            while (!queue.isEmpty()) {
                Point current = queue.poll();
                if (current.equals(target)) {
                    break;
                }

                for (Direction direction : Direction.values()) {
                    Point neighbor = new Point(
                            current.x + direction.getOffset().x,
                            current.y + direction.getOffset().y);

                    if (visited.contains(neighbor) || model.getGrid().getEntityAt(neighbor) != null) {
                        continue;
                    }

                    visited.add(neighbor);
                    queue.add(neighbor);
                    cameFrom.put(neighbor, current);
                }
            }

            if (!cameFrom.containsKey(target)) {
                JOptionPane.showMessageDialog(view, "No path to target!");
                return;
            }

            LinkedList<Point> path = new LinkedList<>();
            Point step = target;
            while (!step.equals(start)) {
                path.addFirst(step);
                step = cameFrom.get(step);
            }

            Timer moveTimer = new Timer(200, e -> {
                if (!path.isEmpty()) {
                    Point nextStep = path.removeFirst();
                    int dx = nextStep.x - model.getPlayer().getPosition().x;
                    int dy = nextStep.y - model.getPlayer().getPosition().y;

                    model.getPlayer().move(dx, dy, model.getGrid().getGridSize(), model.getGrid());
                    view.updateView();
                } else {
                    ((Timer) e.getSource()).stop();
                }
            });
            moveTimer.start();
        }
    }
}
