package core;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import Entities.*;
import Entities.Entity.Direction;
import Entities.Resources.EnergyNode;
import Entities.Resources.MetalResource;
import Entities.Resources.OreResource;
import Entities.Resources.OxygenSupply;
import Entities.markets.Market;
import interfaces.Serializable;

import java.util.List;
import java.util.ArrayList;
import java.awt.Point;

/**
 * The Grid class represents a 2D grid that contains various entities, such as
 * resources.
 * It provides methods to add, remove, and retrieve entities in the grid.
 *
 * @author Wenxiang Zhang
 */
public class Grid implements Serializable {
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
        addEntity(new Market(new Point(5, 5)));
    }

    /**
     * Populates the grid with resources at each grid position.
     * Each resource can either be Laborious or Timed based on a random chance.
     */
    private void generateResources() {
        Random random = new Random();
        for (int i = 0; i < gridSize; i++) {
            for (int j = 0; j < gridSize; j++) {
                // Skip player start position
                if (i == 0 && j == 0 || i == 5 && j == 5)
                    continue;

                Point position = new Point(i, j);

                // Decide if a resource will be generated
                if (Math.random() < 0.1) {
                    Resource resource = generateRandomResource(random, position);
                    if (resource != null) {
                        addEntity(resource);
                    }
                }
            }
        }
    }

    /**
     * Generates a random resource at the given position.
     *
     * @param random   The Random object for random number generation
     * @param position The position where the resource will be generated
     * @return A new Resource object, or null if no resource should be generated
     */
    private Resource generateRandomResource(Random random, Point position) {
        if (Math.random() < 0.5) {
            // Generate Laborious resources
            return random.nextBoolean() ? new OreResource(position) : new MetalResource(position);
        } else {
            // Generate Timed resources
            return random.nextBoolean() ? new EnergyNode(position) : new OxygenSupply(position);
        }
    }

    /**
     * Adds an entity to the grid at the entity's specified position.
     * If the position is already occupied, the entity is not added.
     *
     * @param entity The entity to be added
     * @return True if the entity was successfully added, false if the position was
     *         already occupied
     */
    public boolean addEntity(Entity entity) {
        // If the position already contains an entity or entity is null, return false
        if (entity == null || entities.containsKey(entity.getPosition())) {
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
     *
     * @param position The position to search for an entity
     * @return The entity at the specified position, or null if none exists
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

    /*
     * Returns a list of nearby resources around the given position.
     * 
     * @param position The position to search for nearby resources
     * 
     * @return A list of nearby resources as Points
     */
    public List<Point> getNearbyResources(Point position) {
        List<Point> nearbyResources = new ArrayList<Point>();

        for (Direction direction : Direction.values()) {
            Point offset = direction.getOffset();
            Point newPosition = new Point(position.x + offset.x, position.y + offset.y);

            // Check if the new position is within the bounds of the map
            if (newPosition.x < 0 || newPosition.x >= gridSize || newPosition.y < 0 || newPosition.y >= gridSize)
                continue;

            // Check if there is a resource at the new position
            Entity resource = getEntityAt(newPosition);
            if (resource != null && resource instanceof Resource)
                nearbyResources.add(newPosition);
        }
        return nearbyResources;
    }

    @Override
    public String serialize() {
        StringBuilder sb = new StringBuilder();

        // Serialize grid size
        sb.append("GridSize:").append(gridSize).append("\n");

        // Serialize all entities in the grid
        sb.append("Entities:\n");
        for (Entity entity : entities.values()) {
            if (entity instanceof Player)
                continue; // Skip serializing the player
            sb.append(entity.serialize()).append("\n");
        }

        return sb.toString();
    }
}
