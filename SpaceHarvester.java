import javax.swing.SwingUtilities;

import core.GameController;
import core.GameModel;
import core.GameView;

public class SpaceHarvester {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameModel model = new GameModel(null, null);
            GameController controller = new GameController();
            GameView view = new GameView();
        });
    }


}
