package Entities;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;

public abstract class Resource extends Entity {
    protected boolean isAvailable = true;
    protected boolean isBeingCollected = false;
    protected int progress = 0; // Collcetion Progress

    protected String inventoryName; // Name to be used in inventory
    protected int collectionTime; // Time to collect the resources
    protected long cooldownDuration; // Cooldown time for the resources

    public Resource(Point position, String inventoryName, int collectionTime, long cooldownDuration) {
        super(position);
        this.inventoryName = inventoryName;
        this.collectionTime = collectionTime;
        this.cooldownDuration = cooldownDuration;
    }

    public String getInventoryName() {
        return inventoryName;
    }

    public int getCollectionTime() {
        return collectionTime;
    }

    public long getCooldownDuration() {
        return cooldownDuration;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public boolean isBeingCollected() {
        return isBeingCollected;
    }

    public void startCollection() {
        if (!isBeingCollected) {
            isBeingCollected = true;
            progress = 0;
        }
    }

    public void stopCollection() {
        isBeingCollected = false;
    }

    public void incrementProgress() {
        if (isBeingCollected) {
            progress += 1;
        }
    }

    public int getProgress() {
        return progress;
    }

    public abstract void collect();

    // A progress bar for collection
    protected void renderProgressBar(Graphics g) {
        if (isBeingCollected) {
            g.setColor(Color.YELLOW);
            g.fillRect(position.x * 50 + 10, position.y * 50 + 5, progress * 30 / collectionTime, 5); // Progress bar
            g.setColor(Color.BLACK);
            g.drawRect(position.x * 50 + 10, position.y * 50 + 5, 30, 5);
        }
    }

    @Override
    public String serialize() {
        StringBuilder sb = new StringBuilder();

        sb.append("Resource,");
        sb.append("InventoryName:").append(inventoryName).append(","); // Serialize inventory name
        sb.append("Position:").append(position.x).append(",").append(position.y).append(","); // Serialize position
        sb.append("CollectionTime:").append(collectionTime).append(","); // Serialize collection time
        sb.append("CooldownDuration:").append(cooldownDuration); // Serialize cooldown duration

        return sb.toString();
    }

}
