package Entities.Resources;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;

public class MetalResource extends LaboriousResource{
    public MetalResource(Point position) {
        super(position, "Metal",100, 3000);
    }

    
    @Override
    public void render(Graphics g) {
        renderLaboriousResource(g, Color.LIGHT_GRAY);
    }
}
