package Entities.Resources;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;

import Entities.Resource;

public class LaboriousResource extends Resource{
    private static final int COLLECTION_TIME = 100;

    public LaboriousResource(Point position) {
        super(position);
    }

    @Override
    public void collect() {
        isAvailable = false;
        isBeingCollected = false;
        progress = 0;
    }

    @Override
    public void render(Graphics g) {
        g.setColor(isAvailable ? Color.BLUE : Color.GRAY);
        g.fillRect(position.x * 50 + 10, position.y * 50 + 10, 30, 30);

        if (isBeingCollected) {
            g.setColor(Color.YELLOW);
            g.fillRect(position.x * 50 + 10, position.y * 50 + 5, progress / (COLLECTION_TIME / 30), 5);
            g.setColor(Color.BLACK);
            g.drawRect(position.x * 50 + 10, position.y * 50 + 5, 30, 5);
        }
    }
    
}
