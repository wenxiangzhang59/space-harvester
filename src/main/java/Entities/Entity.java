package Entities;

import java.awt.Graphics;
import java.awt.Point;

import interfaces.Serializable;

public abstract class Entity implements Serializable {
    protected final Point position;

    public Entity(Point position) {
        this.position = position;
    }

    public Point getPosition() {
        return position;
    }

    public void setPosition(Point position) {
        this.position.setLocation(position);
    }

    // Direction Enum
    public enum Direction {
        UP, DOWN, LEFT, RIGHT;

        public Point getOffset() {
            switch (this) {
                case UP:
                    return new Point(0, -1);
                case DOWN:
                    return new Point(0, 1);
                case LEFT:
                    return new Point(-1, 0);
                case RIGHT:
                    return new Point(1, 0);
                default:
                    throw new IllegalStateException("Unexpected value: " + this);
            }
        }

    }

    public abstract void render(Graphics g);
}
