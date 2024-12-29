package inventory;

import java.util.HashMap;
import java.util.Map;

import recipes.Recipe;

public class Inventory {
    private final Map<String, Integer> resources; // Stores the quantity of each resource
    private final Map<String, Integer> machines; // Stores the quantity of each machine
    private int money; // Tracks the player's current money

    public Inventory() {
        this.resources = new HashMap<>();
        this.machines = new HashMap<>();
        this.money = 0; // Initialize with zero money
    }

    /**
     * Adds a specific quantity of a resource to the inventory.
     *
     * @param resourceName The name of the resource.
     * @param quantity     The quantity to add (can be negative to deduct).
     */
    public void addResource(String resourceName, int quantity) {
        resources.put(resourceName, resources.getOrDefault(resourceName, 0) + quantity);
        if (resources.get(resourceName) <= 0) {
            resources.remove(resourceName); // Remove resource if quantity is zero or less
        }
    }

    /**
     * Returns the map of resources in the inventory.
     *
     * @return A map of resource names to their quantities.
     */
    public Map<String, Integer> getResources() {
        return resources;
    }

    /**
     * Adds a specific quantity of a machine to the inventory.
     *
     * @param machineName The name of the machine.
     * @param quantity    The quantity to add (can be negative to deduct).
     */
    public void addMachine(String machineName, int quantity) {
        machines.put(machineName, machines.getOrDefault(machineName, 0) + quantity);
        if (machines.get(machineName) <= 0) {
            machines.remove(machineName); // Remove machine if quantity is zero or less
        }
    }

    /**
     * Returns the map of machines in the inventory.
     *
     * @return A map of machine names to their quantities.
     */
    public Map<String, Integer> getMachines() {
        return machines;
    }

    /**
     * Checks if a recipe can be applied based on the resources in the inventory.
     *
     * @param recipe The recipe to check.
     * @return True if the recipe can be applied, false otherwise.
     */
    public boolean canApplyRecipe(Recipe recipe) {
        for (Map.Entry<String, Integer> entry : recipe.getInputs().entrySet()) {
            if (resources.getOrDefault(entry.getKey(), 0) < entry.getValue()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Applies a recipe, deducting inputs and adding the output.
     *
     * @param recipe The recipe to apply.
     */
    public void applyRecipe(Recipe recipe) {
        // Deduct inputs
        for (Map.Entry<String, Integer> entry : recipe.getInputs().entrySet()) {
            addResource(entry.getKey(), -entry.getValue());
        }
        // Add outputs
        addResource(recipe.getOutput(), recipe.getOutputQuantity());
    }

    /**
     * Adds money to the inventory. Can also deduct money if the value is negative.
     *
     * @param amount The amount of money to add (or deduct if negative).
     */
    public void addMoney(int amount) {
        this.money += amount;
        if (this.money < 0) {
            this.money = 0; // Prevent negative money
        }
    }

    /**
     * Returns the current amount of money the player has.
     *
     * @return The player's current money.
     */
    public int getMoney() {
        return money;
    }
}