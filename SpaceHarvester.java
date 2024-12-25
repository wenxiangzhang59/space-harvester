import javax.swing.SwingUtilities;

public class SpaceHarvester {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameModel model = new GameModel();
            GameController controller = new GameController();
            GameView view = new GameView();
        });
    }


}
