package core;

import Entities.Entity.Direction;

import java.awt.Point;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import Entities.Entity;
import Entities.Player;
import Entities.Resource;
import Entities.machines.FactoryMachine;
import Entities.machines.HarvestMachine;
import Entities.machines.Machine;

/**
 * The GameModel class represents the core model of the game,
 * including the grid and the player. It provides methods to interact with the
 * game,
 * such as moving the player and collecting resources.
 * 
 * @author Wenxiang Zhang
 */
public class GameModel {
    // The grid where the game is played
    public final Grid grid;

    // The player interacting with the grid
    private final Player player;

    /**
     * Constructs a GameModel with a given grid and player.
     * 
     * @param grid   The grid on which the game takes place
     * @param player The player who interacts with the grid
     */
    public GameModel(Grid grid, Player player) {
        this.grid = grid;
        this.player = player;
        grid.addEntity(player);
    }

    /**
     * Returns the grid associated with this game model.
     * 
     * @return The grid of the game
     */
    public Grid getGrid() {
        return grid;
    }

    /**
     * Returns the player associated with this game model.
     * 
     * @return The player in the game
     */
    public Player getPlayer() {
        return player;
    }

    /**
     * Moves the player by the specified amounts along the x and y axes.
     * The movement is constrained by the grid size.
     * 
     * @param dx The change in the x direction (horizontal movement)
     * @param dy The change in the y direction (vertical movement)
     */
    public void movePlayer(int dx, int dy) {
        player.move(dx, dy, grid.getGridSize(), grid);
    }

    /**
     * Moves the player according to the given Direction
     * The movement is constrained by the grid size.
     * 
     * @param direction Direction to move
     */
    public void movePlayer(Direction direction) {
        player.setDirection(direction);
        Point offset = direction.getOffset();
        player.move(offset.x, offset.y, grid.getGridSize(), grid);
    }

    /**
     * Gets the entity in player's current facing direction
     * 
     * @return the entity in player's current facing direction
     */
    public Entity getEntityInDirection() {
        Point offset = player.getDirection().getOffset();
        Point targetPosition = new Point(player.getPosition().x + offset.x, player.getPosition().y + offset.y);
        return grid.getEntityAt(targetPosition);
    }

    /**
     * Collects the specified resource, if it is not null.
     * The resource is marked as collected and can no longer be interacted with.
     * 
     * @param resource The resource to be collected
     */
    public void collectResource(Resource resource) {
        if (resource != null) {
            resource.collect();
        }
    }

    public void saveGame(String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            // Save Player information
            writer.write("Player\n");
            writer.write("Position:" + player.getPosition().x + "," + player.getPosition().y + "\n");
            writer.write("Direction:" + player.getDirection() + "\n");

            // Save Inventory information
            writer.write("Inventory\n");
            writer.write("Money:" + player.getInventory().getMoney() + "\n");

            writer.write("Resources:\n");
            for (var entry : player.getInventory().getResources().entrySet()) {
                writer.write(entry.getKey() + ":" + entry.getValue() + "\n");
            }

            writer.write("Machines:\n");
            for (Machine machine : player.getInventory().getMachines()) {
                writer.write(machine.getClass().getSimpleName() + "," +
                        machine.getMachineType() + "\n");
            }

            // Save Grid information
            writer.write("Grid\n");
            writer.write("Size:" + grid.getGridSize() + "\n");

            for (Entity entity : grid.getAllEntities()) {
                if (entity instanceof Resource resource) {
                    writer.write("Resource:" + resource.getInventoryName() + "," +
                            resource.getPosition().x + "," +
                            resource.getPosition().y + "\n");
                } else if (entity instanceof Machine machine) {
                    if (machine instanceof HarvestMachine harvestMachine) {
                        writer.write("Machine:" + harvestMachine.getClass().getSimpleName() + "," +
                                harvestMachine.getPosition().x + "," +
                                harvestMachine.getPosition().y + "," +
                                harvestMachine.getMachineType() + "," +
                                harvestMachine.getTargetResourcePosition().x + "," +
                                harvestMachine.getTargetResourcePosition().y + "," +
                                harvestMachine.isBroken() + "," + "\n");

                    } else if (machine instanceof FactoryMachine factoryMachine) {
                        writer.write("Machine:" + factoryMachine.getClass().getSimpleName() + "," +
                                factoryMachine.getPosition().x + "," +
                                factoryMachine.getPosition().y + "," +
                                factoryMachine.getMachineType() + "," +
                                factoryMachine.isBroken() + "," + "\n");

                    }

                }
            }

            writer.write("End\n");
            System.out.println("Game saved successfully to " + filePath);
        } catch (IOException e) {
            System.err.println("Error saving game: " + e.getMessage());
        }
    }
}
