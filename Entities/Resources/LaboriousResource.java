package Entities.Resources;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;

import Entities.Resource;

public class LaboriousResource extends Resource {
    private static final int COLLECTION_TIME = 100;
    private long cooldownEndTime;

    public LaboriousResource(Point position, String inventoryName, int collectionTime, long cooldownDuration) {
        super(position, inventoryName, collectionTime, cooldownDuration);
    }

    @Override
    public boolean isAvailable() {
        // Check if resource is available based on cooldown timer
        if (!isAvailable && System.currentTimeMillis() > cooldownEndTime) {
            isAvailable = true;
        }
        return isAvailable;
    }

    @Override
    public void collect() {
        isAvailable = false;
        isBeingCollected = false;
        progress = 0;
        cooldownEndTime = System.currentTimeMillis() + cooldownDuration; // Set cooldown timer
    }

    protected void renderLaboriousResource(Graphics g, Color availableColor) {
        g.setColor(isAvailable() ? availableColor : Color.GRAY); // Gray when unavailable
        g.fillRect(position.x * 50 + 10, position.y * 50 + 10, 30, 30);

        // Draw overlay symbols for different states
        if (!isAvailable()) {
            // Draw an X for unavailable
            g.setColor(Color.RED);
            g.drawLine(position.x * 50 + 10, position.y * 50 + 10, position.x * 50 + 40, position.y * 50 + 40);
            g.drawLine(position.x * 50 + 40, position.y * 50 + 10, position.x * 50 + 10, position.y * 50 + 40);
        } else if (!isBeingCollected() && isAvailable()) {
            // Draw a checkmark for ready-to-collect
            g.setColor(Color.GREEN);
            g.drawLine(position.x * 50 + 15, position.y * 50 + 25, position.x * 50 + 20, position.y * 50 + 35);
            g.drawLine(position.x * 50 + 20, position.y * 50 + 35, position.x * 50 + 35, position.y * 50 + 15);
        }

        renderProgressBar(g);
    }

    @Override
    public void render(Graphics g) {
        renderLaboriousResource(g, Color.BLUE);
    }
}
