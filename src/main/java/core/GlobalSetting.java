package core;

/**
 * A global settings class that manages shared configurations for the game.
 * 
 * This class contains static fields and methods to access and modify global
 * settings, such as the game's base speed, grid visibility, and initial player
 * money.
 * These settings apply to all instances of the game and are intended to be
 * accessible globally.
 * 
 * @author Wenxiang Zhang
 */
public class GlobalSetting {

    /**
     * The base speed for game mechanics, represented as an integer.
     * This value determines the time interval (in milliseconds) for various timed
     * actions in the game.
     */
    public static int baseSpeed = 50;

    /**
     * Indicates whether the grid should be displayed in the game.
     * If true, the grid will be visible; otherwise, it will be hidden.
     */
    public static boolean showGrid = true;

    /**
     * The initial amount of money the player starts with.
     * This value is used to initialize the player's resources at the beginning of a
     * game.
     */
    public static int initialPlayerMoney = 100;

    /**
     * Sets the base speed for game mechanics.
     *
     * @param speed The new base speed
     */
    public static void setBaseSpeed(int speed) {
        baseSpeed = speed;
    }

    /**
     * Gets the current base speed for game mechanics.
     *
     * @return The base speed.
     */
    public static int getBaseSpeed() {
        return baseSpeed;
    }

    /**
     * Sets whether the grid should be displayed in the game.
     *
     * @param show True to show the grid, false to hide it.
     */
    public static void setShowGrid(boolean show) {
        showGrid = show;
    }

    /**
     * Gets the current setting for grid visibility.
     *
     * @return True if the grid is visible, false otherwise.
     */
    public static boolean isShowGrid() {
        return showGrid;
    }

    /**
     * Sets the initial amount of money the player starts with.
     *
     * @param money The new initial player money.
     */
    public static void setInitialPlayerMoney(int money) {
        initialPlayerMoney = money;
    }

    /**
     * Gets the current initial amount of money the player starts with.
     *
     * @return The initial player money.
     */
    public static int getInitialPlayerMoney() {
        return initialPlayerMoney;
    }
}
