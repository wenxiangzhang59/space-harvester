import Entities.Player;
import Entities.Resource;

public class GameModel{
    public final Grid grid;
    private final Player player;

    public GameModel(Grid grid, Player player) {
        this.grid = grid;
        this.player = player;
    }

    public Grid getGrid() {
        return grid;
    }

    public Player getPlayer() {
        return player;
    }

    public void movePlayer(int dx, int dy) {
        player.move(dx, dy, grid.getGridSize());
    }

    public Resource getResourceAtPlayer() {
        //TODO
        throw new UnsupportedOperationException("unimplemented method getEntityAtPlayer");
    }

    public void collectResource(Resource resource) {
        if(resource != null) {
            resource.collect();
        }
    }


}