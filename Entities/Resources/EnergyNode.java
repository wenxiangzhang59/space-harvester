package Entities.Resources;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;

public class EnergyNode extends TimedResource{
    public EnergyNode(Point position) {
        super(position, "Energy", 50, 2000);
    }

    @Override
    public void render(Graphics g) {
        renderTimedResource(g, Color.YELLOW);
    }
}