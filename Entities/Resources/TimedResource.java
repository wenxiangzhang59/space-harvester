package Entities.Resources;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;

import Entities.Resource;

public class TimedResource extends Resource {
    private boolean isReadyToCollect = false;
    private long cooldownEndTime;

    public TimedResource(Point position, String inventoryName, int collectionTime, long cooldownDuration) {
        super(position, inventoryName, collectionTime, cooldownDuration);
    }

    @Override
    public boolean isAvailable() {
        // Update availability based on cooldown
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
            // When resource is ready to collect, reset states
            isReadyToCollect = false;
            isAvailable = false;
            cooldownEndTime = System.currentTimeMillis() + cooldownDuration;
        } else {
            // If directly collected without readiness, trigger cooldown
            isAvailable = false;
            cooldownEndTime = System.currentTimeMillis() + cooldownDuration;
        }
    }

    public void renderTimedResource(Graphics g, Color availableColor) {
        // Draw the resource with different colors based on state
        if (isAvailable()) {
            g.setColor(availableColor);
        } else if (isReadyToCollect) {
            g.setColor(Color.ORANGE); // Highlight when ready to collect
        } else {
            g.setColor(Color.GRAY); // Gray when in cooldown
        }
        g.fillRect(position.x * 50 + 10, position.y * 50 + 10, 30, 30);

        // Draw overlay symbols for different states
        if (!isAvailable()) {
            // Draw an X for cooldown
            g.setColor(Color.RED);
            g.drawLine(position.x * 50 + 10, position.y * 50 + 10, position.x * 50 + 40, position.y * 50 + 40);
            g.drawLine(position.x * 50 + 40, position.y * 50 + 10, position.x * 50 + 10, position.y * 50 + 40);
        } else if (isReadyToCollect()) {
            // Draw a checkmark for ready-to-collect
            g.setColor(Color.GREEN);
            g.drawLine(position.x * 50 + 15, position.y * 50 + 25, position.x * 50 + 20, position.y * 50 + 35);
            g.drawLine(position.x * 50 + 20, position.y * 50 + 35, position.x * 50 + 35, position.y * 50 + 15);
        }

        renderProgressBar(g); // Draw progress bar if applicable
    }

    @Override
    public void render(Graphics g) {
        // Default render logic for subclasses to override
    }
}
