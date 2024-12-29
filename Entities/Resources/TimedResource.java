package Entities.Resources;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;

import Entities.Resource;

public class TimedResource extends Resource{
    public boolean isReadyToCollect = false;
    private long cooldownEndTime;
    private static final long COOLDOWN_DURATION = 3000;

    public TimedResource(Point position, String inventoryName, int collectionTime, long cooldownDuration) {
        super(position, inventoryName, collectionTime, cooldownDuration);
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


    public void renderTimedResource(Graphics g, Color availableColor) {
        if (isAvailable) {
            g.setColor(availableColor);
        } else if (isReadyToCollect) {
            g.setColor(Color.ORANGE); // Highlight when ready to collect
        } else {
            g.setColor(Color.GRAY);
        }
        g.fillRect(position.x * 50 + 10, position.y * 50 + 10, 30, 30);
       
        renderProgressBar(g);
    }


    @Override
    public void render(Graphics g) {
        g.setColor(isAvailable ? Color.GREEN : Color.GRAY);
        g.fillRect(position.x * 50 + 10, position.y * 50 + 10, 30, 30);

        if (isBeingCollected) {
            g.setColor(Color.YELLOW);
            g.fillRect(position.x * 50 + 10, position.y * 50 + 5, progress / 3, 5);
            g.setColor(Color.BLACK);
            g.drawRect(position.x * 50 + 10, position.y * 50 + 5, 30, 5);
        } else if (isReadyToCollect) {
            g.setColor(Color.ORANGE);
            g.drawRect(position.x * 50 + 10, position.y * 50 + 10, 30, 30);
        }
    }


    
    
}
