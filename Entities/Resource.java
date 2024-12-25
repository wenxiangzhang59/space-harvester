package Entities;

import java.awt.Point;

public class Resource extends Entity{
    private final ResourceType type;

    public Resource(Point position, ResourceType type) {
        super(position);
        this.type = type;
    }


    public enum ResourceType{
        LABORIOUS, TIMED;
    }


    public void collect() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'collect'");
    }
}
