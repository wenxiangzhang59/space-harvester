package Entities.Resources;

import java.awt.Graphics;
import java.awt.Point;

import Entities.Resource;

public class TimedResource extends Resource{
    public boolean isReadyToCollect = false;
    private long cooldownEndTime;
    private static final long COOLDOWN_DURATION = 3000;

    public TimedResource(Point position) {
        super(position);
    }


    @Override
    public boolean isAvailable() {
        if (!isAvailable && System.currentTimeMillis() > cooldownEndTime) {
            isAvailable = true;
            isReadyToCollect = false;
        }
        return isAvailable;
    }

    public boolean isReadyToCollect() {
        return isReadyToCollect;
    }

    public void markReadyToCollect() {
        isReadyToCollect = true;
    }

    public long getRemainingCooldown() {
        return isAvailable ? 0 : Math.max(0, cooldownEndTime - System.currentTimeMillis());
    }

    @Override
    public void collect() {
        if (isReadyToCollect) {
            isReadyToCollect = false;
            isBeingCollected = false;
        } else {
            isAvailable = false;
            cooldownEndTime = System.currentTimeMillis() + COOLDOWN_DURATION;
        }
    }

    @Override
    public void render(Graphics g) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'render'");
    }


    
    
}
