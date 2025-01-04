package core;

public class Setting {
    private int baseSpeed; // Base speed for the game mechanics
    private boolean showGrid; // Whether the grid should be displayed
    private int initialPlayerMoney; // Player's initial money

    public Setting() {
        // Default settings
        this.baseSpeed = 1;
        this.showGrid = true;
        this.initialPlayerMoney = 100;
    }

    // Getters and Setters
    public int getBaseSpeed() {
        return baseSpeed;
    }

    public void setBaseSpeed(int baseSpeed) {
        this.baseSpeed = baseSpeed;
    }

    public boolean isShowGrid() {
        return showGrid;
    }

    public void setShowGrid(boolean showGrid) {
        this.showGrid = showGrid;
    }

    public int getInitialPlayerMoney() {
        return initialPlayerMoney;
    }

    public void setInitialPlayerMoney(int initialPlayerMoney) {
        this.initialPlayerMoney = initialPlayerMoney;
    }
}
