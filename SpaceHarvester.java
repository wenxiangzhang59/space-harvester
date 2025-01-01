import javax.swing.SwingUtilities;

import panels.WelcomeScreen;

public class SpaceHarvester {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new WelcomeScreen();
        });
    }
}
