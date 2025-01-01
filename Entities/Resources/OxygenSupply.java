package Entities.Resources;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;

public class OxygenSupply extends TimedResource {
    public OxygenSupply(Point position) {
        super(position, "Oxygen", 80, 2500);
    }

    @Override
    public void render(Graphics g) {
        renderTimedResource(g, Color.BLUE);
    }
}
