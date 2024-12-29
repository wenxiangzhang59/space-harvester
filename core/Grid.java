package core;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import Entities.*;
import Entities.Resources.LaboriousResource;
import Entities.Resources.TimedResource;

import java.awt.Point;

/**
 * The Grid class represents a 2D grid that contains various entities, such as resources.
 * It provides methods to add, remove, and retrieve entities in the grid.
 *
 * @author Wenxiang Zhang
 */
public class Grid {
    // The size of the grid (width and height)
    private final int gridSize;
    
    // A map to store entities in the grid, using the Point (coordinates) as the key
    private final Map<Point, Entity> entities;

    /**
     * Constructs a Grid with a given size and initializes the entity collection.
     * It also generates resources to populate the grid.
     * 
     * @param gridSize The size of the grid (both width and height)
     */
    public Grid(int gridSize) {
        this.gridSize = gridSize;
        this.entities = new HashMap<>();
        
        // Generate resources to populate the grid
        generateResources();
    }

    /**
     * Populates the grid with resources at each grid position.
     * Each resource can either be LABORIOUS or TIMED based on a random chance.
     */
    private void generateResources() {
        Random random = new Random();
        for (int i = 0; i < gridSize; i++) {
            for (int j = 0; j < gridSize; j++) {
                if (i == 0 && j == 0)continue;
                Point position = new Point(i, j);
                if (Math.random() < 0.3 && !entities.containsKey(position)) {
                    Resource resource = random.nextBoolean() ? new LaboriousResource(position) : new TimedResource(position);
                    addEntity(resource);
                }
            }
        }
    }

    /**
     * Adds an entity to the grid at the entity's specified position.
     * If the position is already occupied, the entity is not added.
     * 
     * @param entity The entity to be added
     * @return True if the entity was successfully added, false if the position was already occupied
     */
    public boolean addEntity(Entity entity) {
        // If the position already contains an entity, return false
        if (entities.containsKey(entity.getPosition())) {
            return false;
        }
        // Add the entity at the specified position
        entities.put(entity.getPosition(), entity);
        return true;
    }

    /**
     * Returns the size of the grid.
     * 
     * @return The size of the grid
     */
    public int getGridSize() {
        return gridSize;
    }

    /**
     * Retrieves the entity located at the specified position.
     * This method is not yet implemented.
     * 
     * @param position The position to search for an entity
     * @return The entity at the specified position (not implemented)
     * @throws UnsupportedOperationException if the method is called
     */
    public Entity getEntityAt(Point position) {
        return entities.get(position);
    }

    /**
     * Removes the entity located at the specified position from the grid.
     * 
     * @param position The position of the entity to be removed
     */
    public void removeEntity(Point position) {
        entities.remove(position);
    }

    /**
     * Returns all the entities currently stored in the grid.
     * 
     * @return An iterable collection of all entities in the grid
     */
    public Iterable<Entity> getAllEntities() {
        return entities.values();
    }
}
