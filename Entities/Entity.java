package Entities;

import java.awt.Point;

public abstract class Entity {
    protected final Point position;

    public Entity (Point position) {
        this.position = position;
    }


    public Point getPosition(){
        return position;
    }

}
