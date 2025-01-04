package Entities.machines;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

import Entities.Entity;
import core.GameModel;
import core.GlobalSetting;

public abstract class Machine extends Entity {
    public static final Map<String, MachineAttributes> MACHINE_TYPES = new HashMap<>();
    protected int BaseSpeed = GlobalSetting.getBaseSpeed();

    static {
        MACHINE_TYPES.put("Basic", new MachineAttributes(50, 1.0, false));
        MACHINE_TYPES.put("XL", new MachineAttributes(100, 0.8, false));
        MACHINE_TYPES.put("Fragile", new MachineAttributes(50, 0.8, true));
        MACHINE_TYPES.put("Fast", new MachineAttributes(80, 1.2, false));
    }

    protected int maxCapacity;
    protected double speedMultiplier;
    protected boolean isFragile;
    protected boolean isBroken;
    protected final Map<String, Integer> inventory;
    protected GameModel model;
    protected double progress;
    protected final double harvestTime;
    protected final String machineType;

    public Machine(Point position, String machineType, GameModel model) {
        super(position);
        MachineAttributes attributes = MACHINE_TYPES.getOrDefault(machineType, MACHINE_TYPES.get("Basic"));
        this.maxCapacity = attributes.getMaxCapacity();
        this.speedMultiplier = attributes.getSpeedMultiplier();
        this.isFragile = attributes.isFragile();

        this.model = model;
        this.isBroken = false;
        this.inventory = new HashMap<>();
        this.harvestTime = 1000.0;
        this.machineType = machineType;
    }

    public void setModel(GameModel model) {
        this.model = model;
    }

    public String getMachineType() {
        return machineType;
    }

    public GameModel getModel() {
        return model;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public int getCurrentCapacity() {
        return inventory.values().stream().mapToInt(Integer::intValue).sum();
    }

    public double getSpeedMultiplier() {
        return speedMultiplier;
    }

    public boolean isFragile() {
        return isFragile;
    }

    public boolean isBroken() {
        return isBroken;
    }

    public void setBroken(boolean broken) {
        isBroken = broken;
    }

    public Map<String, Integer> getInventory() {
        return inventory;
    }

    public void addResource(String resourceType, int quantity) {
        inventory.put(resourceType, inventory.getOrDefault(resourceType, 0) + quantity);
    }

    public abstract void performAction();

    public void repair() {
    };

    public String toString() {
        return getClass().getSimpleName() + " (Capacity: " + maxCapacity + ", Speed: " + speedMultiplier + ", Fragile: "
                + isFragile + ")";
    }

}
