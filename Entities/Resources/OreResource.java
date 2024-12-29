package Entities.Resources;

import java.awt.Graphics;
import java.awt.Point;

public class OreResource extends LaboriousResource{
    public OreResource(Point position) {
        super(position, "Ore",150, 5000);
    }

    
    @Override
    public void render(Graphics g) {
        renderProgressBar(g);
    }
}
