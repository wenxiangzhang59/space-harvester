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

    // Direction Enum
    public enum Direction {
        UP, DOWN, LEFT, RIGHT;

        public Point getOffset() {
            return switch (this) {
                case UP -> new Point(0, -1);
                case DOWN -> new Point(0, 1);
                case LEFT -> new Point(-1, 0);
                case RIGHT -> new Point(1, 0);
            };
        }
    }
}
