package Entities.machines;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

import Entities.Entity;

public abstract class Machine extends Entity {
    protected final Map<String, Integer> inventory; // Machine's inventory
    protected final int maxCapacity; // Maximum capacity for stored resources
    protected final int workSpeed; // Work speed of the machine
    protected boolean isBroken; // Machine's state

    public Machine(Point position, int maxCapacity, int workSpeed) {
        super(position);
        this.inventory = new HashMap<>();
        this.maxCapacity = maxCapacity;
        this.workSpeed = workSpeed;
        this.isBroken = false;
    }

    public Map<String, Integer> getInventory() {
        return inventory;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public int getWorkSpeed() {
        return workSpeed;
    }

    public boolean isBroken() {
        return isBroken;
    }

    public void repair() {
        isBroken = false;
    }

    public abstract void performAction(); // Perform the machine's specific action

    @Override
    public abstract void render(Graphics g);

    @Override
    public String toString() {
        return getClass().getSimpleName() +
                " (Capacity: " + maxCapacity +
                ", Speed: " + workSpeed +
                ", Fragile: " + isBroken + ")";
    }
}
