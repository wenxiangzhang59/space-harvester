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
    public static int baseSpeed = 50; // Base speed for the game mechanics
    public static boolean showGrid = true; // Whether the grid should be displayed
    public static int initialPlayerMoney = 100; // Player's initial money

    // Optional: Static methods for more controlled access
    public static void setBaseSpeed(int speed) {
        baseSpeed = speed;
    }

    public static int getBaseSpeed() {
        return baseSpeed;
    }

    public static void setShowGrid(boolean show) {
        showGrid = show;
    }

    public static boolean isShowGrid() {
        return showGrid;
    }

    public static void setInitialPlayerMoney(int money) {
        initialPlayerMoney = money;
    }

    public static int getInitialPlayerMoney() {
        return initialPlayerMoney;
    }
}
