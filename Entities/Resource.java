package Entities;

import java.awt.Point;

public abstract class Resource extends Entity{
    protected boolean isAvailable = true;
    protected boolean isBeingCollected = false;
    protected int progress = 0; // Collcetion Progress

    protected String inventoryName; //Name to be used in inventory
    protected int collectionTime; //Time to collect the resources
    protected long cooldownDuration; // Cooldown time for the resources

    public Resource(Point position, String inventoryName, int collectionTime, long cooldownDuration) {
        super(position);
        this.inventoryName = inventoryName;
        this.collectionTime = collectionTime;
        this.cooldownDuration = cooldownDuration;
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
    
        
    
}
