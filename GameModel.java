import Entities.Player;
import Entities.Resource;

/**
 * The GameModel class represents the core model of the game,
 * including the grid and the player. It provides methods to interact with the game,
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
     * @param grid The grid on which the game takes place
     * @param player The player who interacts with the grid
     */
    public GameModel(Grid grid, Player player) {
        this.grid = grid;
        this.player = player;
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
        player.move(dx, dy, grid.getGridSize());
    }

    /**
     * Retrieves the resource located at the player's current position.
     * This method is not yet implemented.
     * 
     * @return The resource at the player's current position (not implemented)
     * @throws UnsupportedOperationException If the method is called before implementation
     */
    public Resource getResourceAtPlayer() {
        //TODO: Implement logic to return the resource at the player's position
        throw new UnsupportedOperationException("Unimplemented method getEntityAtPlayer");
    }

    /**
     * Collects the specified resource, if it is not null.
     * The resource is marked as collected and can no longer be interacted with.
     * 
     * @param resource The resource to be collected
     */
    public void collectResource(Resource resource) {
        if(resource != null) {
            resource.collect();
        }
    }
}
