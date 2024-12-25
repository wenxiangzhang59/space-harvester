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
}
