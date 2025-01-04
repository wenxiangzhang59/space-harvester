package Entities;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import core.Grid;
import inventory.Inventory;

/**
 * The Player class represents a player in the game. The player has a position
 * and a direction,
 * and can move within the grid. The class provides methods for moving the
 * player and retrieving
 * or changing the player's direction.
 * 
 * @author Wenxiang Zhang
 */
public class Player extends Entity {
    // The direction the player is facing
    private Direction direction;
    // Indicates wether the player can move(like collecting laborious resources)
    private boolean isBlocked;
    private static final String PLAYER_IMAGE_PATH = "src\\main\\resources\\Player.png";
    private java.awt.image.BufferedImage playerImage;

    private final Inventory inventory;

    /**
     * Constructs a Player with a given starting position and direction.
     * 
     * @param startPosition  The starting position of the player
     * @param startDirection The starting direction the player is facing
     */
    public Player(Point startPosition, Direction startDirection) {
        super(startPosition);
        this.direction = startDirection;
        this.isBlocked = false;
        this.inventory = new Inventory();

        loadPlayerImage();
    }

    public Player(Point startPosition, Direction startDirection, Inventory inventory) {
        super(startPosition);
        this.direction = startDirection;
        this.isBlocked = false;
        this.inventory = inventory;

        loadPlayerImage();
    }

    /**
     * Moves the player by the specified amounts along the x and y axes,
     * constrained by the grid size. The player can only move to an empty
     * space within the grid if he is not blocked.
     * 
     * @param dx       The change in the x direction (horizontal movement)
     * @param dy       The change in the y direction (vertical movement)
     * @param gridSize The size of the grid (used to constrain movement)
     * @param grid     The grid object used to check if the target space is empty
     */
    public void move(int dx, int dy, int gridSize, Grid grid) {
        if (isBlocked)
            return;

        int newX = position.x + dx;
        int newY = position.y + dy;
        Point newPoint = new Point(newX, newY);

        // Check if the new position is within the grid bounds and if the target block
        // is empty
        if (newX >= 0 && newX < gridSize && newY >= 0 && newY < gridSize && grid.getEntityAt(newPoint) == null) {
            position.setLocation(newX, newY);
        }
    }

    /**
     * Returns the current position of the player.
     * 
     * @return The player's current position as a Point object
     */
    public Point getPosition() {
        return this.position;
    }

    /**
     * Returns the inventory of the player.
     * 
     * @return The player's inventory as an Inventory object
     */
    public Inventory getInventory() {
        return inventory;
    }

    /**
     * Returns the block state of the player.
     * 
     * @return The player's current block state
     */
    public boolean isBlocked() {
        return isBlocked;
    }

    /**
     * Sets the block state of the player
     * 
     * @param direction The new block state to set for the player
     */
    public void setBlocked(boolean blocked) {
        this.isBlocked = blocked;
    }

    /**
     * Sets the direction the player is facing if he's not blocked.
     * 
     * @param direction The new direction to set for the player
     */
    public void setDirection(Direction direction) {
        if (isBlocked) {
            System.out.println("Player is blocked, cannot change direction.");
            return;
        }
        this.direction = direction;
    }

    /**
     * Returns the current direction the player is facing.
     * 
     * @return The player's current direction
     */
    public Direction getDirection() {
        return direction;
    }

    /**
     * Loads the player image from a file.
     */
    private void loadPlayerImage() {
        try {
            // Replace with the path to your player image
            playerImage = ImageIO.read(new File(PLAYER_IMAGE_PATH));
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Failed to load player image.");
        }
    }

    @Override
    public void render(Graphics g) {
        if (playerImage != null) {
            // Draw the player image
            g.drawImage(playerImage, position.x * 50, position.y * 50, 50, 50, null);
        } else {
            // Fallback: Draw a simple oval if the image fails to load
            g.setColor(Color.RED);
            g.fillOval(position.x * 50 + 5, position.y * 50 + 5, 40, 40);
        }

        // Draw player direction indicator
        g.setColor(Color.YELLOW);
        Point offset = direction.getOffset();
        int centerX = position.x * 50 + 25;
        int centerY = position.y * 50 + 25;
        g.drawLine(centerX, centerY, centerX + offset.x * 20, centerY + offset.y * 20);
    }

    @Override
    public String serialize() {
        StringBuilder sb = new StringBuilder();

        // Serialize player position and direction
        sb.append("Player,");
        sb.append("Position:").append(position.x).append(",").append(position.y).append(";");
        sb.append("Direction:").append(direction).append(";\n");

        // Serialize inventory
        sb.append("Inventory:\n");
        sb.append(inventory.serialize()); // Call Inventory's serialize method

        return sb.toString();
    }

}
