import java.util.HashMap;
import java.util.Map;

import Entities.*;
import Entities.Resource.ResourceType;

import java.awt.Point;


public class Grid {
    private final int gridSize;
    private final Map<Point, Entity> entities;


    public Grid(int gridSize) {
        this.gridSize = gridSize;
        this.entities = new HashMap<>();
        generateResources();
    };

    private void generateResources() {
        for (int i = 0;i < gridSize; i++) {
            for (int j  = 0; j < gridSize; j++) {
                addEntity(new Resource(new Point(i, j), 
                Math.random() < 0.5 ? ResourceType.LABORIOUS: ResourceType.TIMED));

            }
        }
    }

    public boolean addEntity(Entity entity) {
        if (entities.containsKey(entity.getPosition())) {
            return false;
        }
        entities.put(entity.getPosition(), entity);
        return true;
    }

    public int getGridSize() {
        return gridSize;
    }

    public Entity getEntityAt(Object position) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getResourceAt'");
    }

    public void removeEntity(Point position) {
        entities.remove(position);
    }


    public Iterable<Entity> getAllEntities() {
        return entities.values();
    }

}
