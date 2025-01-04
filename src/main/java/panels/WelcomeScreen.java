package panels;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.image.BufferedImage;

import Entities.Entity.Direction;
import Entities.Player;
import core.GameController;
import core.GameModel;
import core.GameView;
import core.Grid;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.io.File;

public class WelcomeScreen {

    private static String backgroundImagePath = "src\\main\\resources\\WelcomePanel.png";
    private JFrame frame;
    private BufferedImage backgroundImage;

    public WelcomeScreen() {
        loadBackgroundImage(); // Load the background image
        initialize();
    }

    private void loadBackgroundImage() {
        try {
            // Replace with the path to your image
            backgroundImage = ImageIO.read(new File(backgroundImagePath));
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Failed to load background image.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void initialize() {
        frame = new JFrame("Welcome to Space Harvester");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600); // Set the size of the welcome screen
        frame.setLayout(new BorderLayout());

        // Center the frame on the screen
        frame.setLocationRelativeTo(null);

        JLabel titleLabel = new JLabel("Welcome to Space Harvester", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24)); // Adjust font size for better visibility
        frame.add(titleLabel, BorderLayout.NORTH);

        BackgroundPanel buttonPanel = new BackgroundPanel(); // Use the custom panel for background
        buttonPanel.setLayout(new GridBagLayout()); // Use GridBagLayout to center buttons

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Add spacing around buttons
        gbc.gridx = 0;
        gbc.gridy = 0;

        JButton continueButton = createStyledButton("Continue Saved Game");
        JButton newGameButton = createStyledButton("Start New Game");
        JButton settingsButton = createStyledButton("Settings");
        JButton exitButton = createStyledButton("Exit");

        continueButton.addActionListener(e -> handleContinueGame());
        newGameButton.addActionListener(e -> handleNewGame());
        settingsButton.addActionListener(e -> handleSettings());
        exitButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(continueButton, gbc);
        gbc.gridy++;
        buttonPanel.add(newGameButton, gbc);
        gbc.gridy++;
        buttonPanel.add(settingsButton, gbc);
        gbc.gridy++;
        buttonPanel.add(exitButton, gbc);

        frame.add(buttonPanel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(200, 40)); // Set uniform size for buttons
        button.setFont(new Font("Arial", Font.PLAIN, 16)); // Adjust font size
        return button;
    }

    private void handleContinueGame() {
        // Logic to load and continue the saved game
        System.out.println("Continuing saved game...");
        frame.dispose(); // Close the welcome screen
        SwingUtilities.invokeLater(() -> {
            try {
                GameModel model = GameModel.loadGame("./savedGames/saved_game.txt");
                GameView view = new GameView(model);
                new GameController(model, view);
            } catch (IOException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, "Failed to load saved game.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private void handleNewGame() {
        // Logic to start a new game
        System.out.println("Starting a new game...");
        frame.dispose(); // Close the welcome screen
        SwingUtilities.invokeLater(() -> {
            Grid grid = new Grid(20); // Initialize a new grid with size 20
            Player player = new Player(new Point(0, 0), Direction.DOWN); // Create a new player at the starting position
            GameModel model = new GameModel(grid, player);
            GameView view = new GameView(model);
            new GameController(model, view); // Connect the controller
        });
    }

    private void handleSettings() {
        // opens the settings panel
        System.out.println("Opening settings...");
        SwingUtilities.invokeLater(() -> new SettingsPanel());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WelcomeScreen());
    }

    // Custom panel class for rendering a background image
    private class BackgroundPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                // Draw the background image scaled to fit the panel
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }
}
