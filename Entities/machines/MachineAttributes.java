package Entities.machines;

public class MachineAttributes {
    private final int maxCapacity;
    private final double speedMultiplier;
    private final boolean isFragile;

    public MachineAttributes(int maxCapacity, double speedMultiplier, boolean isFragile) {
        this.maxCapacity = maxCapacity;
        this.speedMultiplier = speedMultiplier;
        this.isFragile = isFragile;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public double getSpeedMultiplier() {
        return speedMultiplier;
    }

    public boolean isFragile() {
        return isFragile;
    }
}
