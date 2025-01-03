package core;

import Entities.Entity.Direction;
import Entities.Resources.EnergyNode;
import Entities.Resources.MetalResource;
import Entities.Resources.OreResource;
import Entities.Resources.OxygenSupply;

import java.awt.Point;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import Entities.Entity;
import Entities.Player;
import Entities.Resource;
import Entities.machines.FactoryMachine;
import Entities.machines.HarvestMachine;
import Entities.machines.Machine;
import inventory.Inventory;
import recipes.Recipe;
import recipes.RecipeManager;

/**
 * The GameModel class represents the core model of the game,
 * including the grid and the player. It provides methods to interact with the
 * game,
 * such as moving the player and collecting resources.
 * 
 * @author Wenxiang Zhang
 */
public class GameModel {
    // The grid where the game is played
    public final Grid grid;

    // The player interacting with the grid
    private final Player player;

    /**
     * Constructs a GameModel with a given grid and player.
     * 
     * @param grid   The grid on which the game takes place
     * @param player The player who interacts with the grid
     */
    public GameModel(Grid grid, Player player) {
        this.grid = grid;
        this.player = player;
        grid.addEntity(player);
    }

    /**
     * Returns the grid associated with this game model.
     * 
     * @return The grid of the game
     */
    public Grid getGrid() {
        return grid;
    }

    /**
     * Returns the player associated with this game model.
     * 
     * @return The player in the game
     */
    public Player getPlayer() {
        return player;
    }

    /**
     * Moves the player by the specified amounts along the x and y axes.
     * The movement is constrained by the grid size.
     * 
     * @param dx The change in the x direction (horizontal movement)
     * @param dy The change in the y direction (vertical movement)
     */
    public void movePlayer(int dx, int dy) {
        player.move(dx, dy, grid.getGridSize(), grid);
    }

    /**
     * Moves the player according to the given Direction
     * The movement is constrained by the grid size.
     * 
     * @param direction Direction to move
     */
    public void movePlayer(Direction direction) {
        player.setDirection(direction);
        Point offset = direction.getOffset();
        player.move(offset.x, offset.y, grid.getGridSize(), grid);
    }

    /**
     * Gets the entity in player's current facing direction
     * 
     * @return the entity in player's current facing direction
     */
    public Entity getEntityInDirection() {
        Point offset = player.getDirection().getOffset();
        Point targetPosition = new Point(player.getPosition().x + offset.x, player.getPosition().y + offset.y);
        return grid.getEntityAt(targetPosition);
    }

    /**
     * Collects the specified resource, if it is not null.
     * The resource is marked as collected and can no longer be interacted with.
     * 
     * @param resource The resource to be collected
     */
    public void collectResource(Resource resource) {
        if (resource != null) {
            resource.collect();
        }
    }

    public void saveGame(String filePath) {
        new Thread(() -> {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
                // Serialize player
                writer.write("Player:\n");
                writer.write(player.serialize());
                writer.write("\n");

                // Serialize grid
                writer.write("Grid:\n");
                writer.write(grid.serialize());
                writer.write("\n");

                System.out.println("Game saved successfully to " + filePath);
            } catch (IOException e) {
                System.err.println("Error saving game: " + e.getMessage());
            }
        }).start();

    }

    public static GameModel loadGame(String filePath) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filePath));
        String line;

        Grid grid = null;
        Player player = null;

        while ((line = reader.readLine()) != null) {
            line = line.trim(); // Trim any leading/trailing whitespace
            if (line.isEmpty())
                continue; // Skip empty lines

            if (line.startsWith("Player:")) {
                // Parse player data
                line = reader.readLine();
                String[] playerData = line.split(",|;");
                Point playerPosition = new Point(
                        Integer.parseInt(playerData[1].split(":")[1]),
                        Integer.parseInt(playerData[2]));
                Direction playerDirection = Direction.valueOf(playerData[3].split(":")[1]);

                // Parse inventory data
                Inventory inventory = new Inventory();
                reader.readLine(); // Skip "Inventory:" line
                while ((line = reader.readLine()) != null && !line.startsWith("Machines:")) {
                    if (line.startsWith("Money:")) {
                        inventory.addMoney(Integer.parseInt(line.split(":")[1]));
                    } else if (line.startsWith("Resources:")) {
                        line = reader.readLine();// Skip "Resources:" line
                    } else if (!line.isEmpty() && line.contains(":")) {
                        String[] resourceData = line.split(":");
                        inventory.addResource(resourceData[0], Integer.parseInt(resourceData[1]));
                    }
                }

                if (line.startsWith("Machines:")) {
                    line = reader.readLine();
                }
                // Parse machines in inventory
                while (line != null && (line.startsWith("FactoryMachine,") || line.startsWith("HarvestMachine,"))) {
                    System.out.println("Parsing machine: " + line);
                    if (line.startsWith("FactoryMachine,")) {
                        String[] factoryData = line.split(",");
                        Point position = new Point(
                                Integer.parseInt(factoryData[1]),
                                Integer.parseInt(factoryData[2]));
                        String machineType = factoryData[3];
                        Recipe recipe = parseRecipe(factoryData[5]);
                        Map<String, Integer> materials = parseInventory(factoryData[5]);
                        Map<String, Integer> outputs = parseInventory(factoryData[6]);
                        FactoryMachine factoryMachine = createFactoryMachine(position, machineType, recipe, materials,
                                outputs);
                        inventory.addMachine(factoryMachine);
                    } else if (line.startsWith("HarvestMachine,")) {
                        String[] machineData = line.split(",");
                        Point position = new Point(
                                Integer.parseInt(machineData[1]),
                                Integer.parseInt(machineData[2]));
                        Point targetResourcePosition = machineData[3].equals("null") ? null
                                : new Point(Integer.parseInt(machineData[3]), Integer.parseInt(machineData[4]));
                        String machineType = machineData[5];
                        Map<String, Integer> inventoryData = parseInventory(machineData[6]);
                        HarvestMachine harvestMachine = createHarvestMachine(position, targetResourcePosition,
                                machineType, inventoryData);
                        inventory.addMachine(harvestMachine);
                    }
                    line = reader.readLine();
                }
                System.out.println("Parsed Inventory," + inventory.serialize());
                player = new Player(playerPosition, playerDirection, inventory);
            } else if (line.startsWith("Grid:")) {
                // Parse grid data
                line = reader.readLine(); // Read grid size
                int gridSize = Integer.parseInt(line.split(":")[1]);
                grid = new Grid(gridSize);

                reader.readLine(); // Skip "Entities:" line
                while ((line = reader.readLine()) != null && !line.equals("End")) {
                    if (line.startsWith("Resource,")) {
                        String[] resourceData = line.split(",");
                        String inventoryName = resourceData[1].split(":")[1];
                        Point resourcePosition = new Point(
                                Integer.parseInt(resourceData[2].split(":")[1]),
                                Integer.parseInt(resourceData[3]));
                        Resource resource = createResource(inventoryName, resourcePosition);
                        grid.addEntity(resource);
                    } else if (line.startsWith("HarvestMachine,")) {
                        String[] machineData = line.split(",");
                        Point position = new Point(
                                Integer.parseInt(machineData[1]),
                                Integer.parseInt(machineData[2]));
                        Point targetResourcePosition = machineData[3].equals("null") ? null
                                : new Point(Integer.parseInt(machineData[3]), Integer.parseInt(machineData[4]));
                        String machineType = machineData[5];
                        Map<String, Integer> inventoryData = parseInventory(machineData[7]);
                        HarvestMachine harvestMachine = createHarvestMachine(position, targetResourcePosition,
                                machineType, inventoryData);
                        grid.addEntity(harvestMachine);
                    } else if (line.startsWith("FactoryMachine,")) {
                        String[] factoryData = line.split(",");
                        Point position = new Point(
                                Integer.parseInt(factoryData[1]),
                                Integer.parseInt(factoryData[2]));
                        String machineType = factoryData[3];
                        Recipe recipe = parseRecipe(factoryData[7]);
                        System.out.println("Parsed Recipe: " + recipe);
                        Map<String, Integer> materials = parseInventory(factoryData[9]);
                        Map<String, Integer> outputs = parseInventory(factoryData[11]);
                        FactoryMachine factoryMachine = createFactoryMachine(position, machineType, recipe, materials,
                                outputs);
                        grid.addEntity(factoryMachine);
                    }
                }
            }
        }

        reader.close();

        if (grid == null || player == null) {
            throw new IllegalStateException("Failed to load game: Missing critical data (Player or Grid).");
        }
        GameModel gameModel = new GameModel(grid, player);

        for (Entity entity : grid.getAllEntities()) {
            if (entity instanceof Machine) {
                ((Machine) entity).setModel(gameModel);
            }
        }

        return gameModel;
    }

    private static Map<String, Integer> parseInventory(String inventoryString) {
        Map<String, Integer> inventory = new HashMap<>();
        if (inventoryString.contains("[")) {
            String content = inventoryString.substring(inventoryString.indexOf("[") + 1, inventoryString.indexOf("]"));
            if (!content.isEmpty()) {
                String[] items = content.split(";");
                for (String item : items) {
                    if (!item.isEmpty()) {
                        String[] parts = item.split(":");
                        inventory.put(parts[0].trim(), Integer.parseInt(parts[1].trim()));
                    }
                }
            }
        }
        return inventory;
    }

    private static Recipe parseRecipe(String recipeString) {
        // System.out.println("Parsing recipe: " + recipeString);
        if (!recipeString.contains("null")) {
            int recipeIndex = Integer.parseInt(recipeString);
            return RecipeManager.getAvailableRecipes().get(recipeIndex);
        }
        return null;
    }

    public static HarvestMachine createHarvestMachine(Point position, Point targetResourcePosition, String machineType,
            Map<String, Integer> inventory) {
        HarvestMachine machine = new HarvestMachine(position, machineType, null);
        machine.setTargetResourcePosition(targetResourcePosition);
        machine.getInventory().putAll(inventory);
        return machine;
    }

    public static FactoryMachine createFactoryMachine(Point position, String machineType, Recipe selectedRecipe,
            Map<String, Integer> materials, Map<String, Integer> outputs) {
        FactoryMachine factoryMachine = new FactoryMachine(position, machineType, null);
        factoryMachine.setSelectedRecipe(selectedRecipe);
        factoryMachine.getMaterials().putAll(materials);
        factoryMachine.getOutputs().putAll(outputs);
        return factoryMachine;
    }

    public static Resource createResource(String inventoryName, Point position) {
        switch (inventoryName) {
            case "Energy":
                return new EnergyNode(position);
            case "Oxygen":
                return new OxygenSupply(position);
            case "Metal":
                return new MetalResource(position);
            case "Ore":
                return new OreResource(position);
            default:
                throw new IllegalArgumentException("Unknown resource type: " + inventoryName);
        }
    }
}
