package Entities;

import java.awt.Point;

public abstract class Resource extends Entity{
    protected boolean isAvailable = true;
    protected boolean isBeingCollected = false;
    protected int progress = 0;

    public Resource(Point position) {
        super(position);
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
