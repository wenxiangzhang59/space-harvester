package core;

import Entities.Entity.Direction;

import java.awt.Point;

import Entities.Entity;
import Entities.Player;
import Entities.Resource;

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

    public void saveGame(String string) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'saveGame'");
    }
}
