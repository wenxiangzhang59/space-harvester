package Entities;

import java.awt.Point;

import core.Grid;

public class Player extends Entity{
    private Direction direction;

    public Player(Point startPosition, Direction startDirection) {
        super(startPosition);
        this.direction = startDirection;
    }

    public void move(int dx, int dy, int gridSize, Grid grid) {
        int newX = position.x + dx;
        int newY = position.y + dy;
        Point newPoint = new Point(newX, newY);
        //checks if point in grid and target bloc is empty
        if (newX >= 0 && newX < gridSize && newY >= 0 && newY < gridSize && grid.getEntityAt(newPoint) == null) {
            position.setLocation(newX, newY);
        }
    }

    public Point getPosition() {
        return this.position;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public Direction getDirection() {
        return direction;
    }
    
}
