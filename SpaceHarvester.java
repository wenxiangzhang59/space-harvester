import java.awt.Point;

import javax.swing.SwingUtilities;

import Entities.Player;
import Entities.Entity.Direction;
import core.GameController;
import core.GameModel;
import core.GameView;
import core.Grid;

public class SpaceHarvester {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Grid grid = new Grid(20);
            Player player = new Player(new Point(0, 0), Direction.DOWN);

            GameModel model = new GameModel(grid, player);
            GameView view = new GameView(model);
            new GameController(model, view);
        });
    }


}
