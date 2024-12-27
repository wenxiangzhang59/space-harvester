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
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'move'");
    }

    public Point getPosition() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPosition'");
    }

    public static void setDirection(Direction direction) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setDirection'");
    }

    public Direction getDirection() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getDirection'");
    }
    
}
