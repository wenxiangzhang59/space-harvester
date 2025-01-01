package Entities.markets;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import java.util.HashMap;
import java.util.Map;

import Entities.Entity;
import Entities.machines.HarvestMachine;
import Entities.machines.Machine;
import inventory.Inventory;

public class Market extends Entity {
    private final Map<String, Integer> resourcePrices;
    private final Map<String, Integer> machinePrices;

    public Market(Point position) {
        super(position);
        resourcePrices = new HashMap<>();
        machinePrices = new HashMap<>();
        initializeMarketItems();
    }

    private void initializeMarketItems() {
        // Example resource prices
        resourcePrices.put("Ore", 10);
        resourcePrices.put("Metal", 20);
        resourcePrices.put("Energy", 30);
        resourcePrices.put("Oxygen", 15);

        // Example machine prices
        machinePrices.put("Basic", 100);
        machinePrices.put("Fast", 150);
        machinePrices.put("XL", 200);
        machinePrices.put("Versatile", 180);
        machinePrices.put("Fragile", 50);
    }

    public Map<String, Integer> getResourcePrices() {
        return resourcePrices;
    }

    public Map<String, Integer> getMachinePrices() {
        return machinePrices;
    }

    /**
     * Allows the player to sell resources.
     *
     * @param resourceName The name of the resource to sell.
     * @param quantity     The quantity of the resource to sell.
     * @param inventory    The player's inventory.
     * @return True if the sale is successful, false otherwise.
     */
    public boolean sellResource(String resourceName, int quantity, Inventory inventory) {
        if (inventory.getResources().getOrDefault(resourceName, 0) < quantity) {
            return false;
        }

        int totalPrice = resourcePrices.getOrDefault(resourceName, 0) * quantity;
        inventory.addMoney(totalPrice);
        inventory.addResource(resourceName, -quantity);
        return true;
    }

    /**
     * Allows the player to buy resources.
     *
     * @param resourceName The name of the resource to buy.
     * @param quantity     The quantity of the resource to buy.
     * @param inventory    The player's inventory.
     * @return True if the purchase is successful, false otherwise.
     */
    public boolean buyResource(String resourceName, int quantity, Inventory inventory) {
        int totalPrice = resourcePrices.getOrDefault(resourceName, 0) * quantity;
        if (inventory.getMoney() < totalPrice) {
            return false;
        }

        inventory.addMoney(-totalPrice);
        inventory.addResource(resourceName, quantity);
        return true;
    }

    /**
     * Allows the player to buy a machine and adds it to their inventory.
     *
     * @param machineName The name of the machine to buy.
     * @param inventory   The player's inventory.
     * @return True if the purchase is successful, false otherwise.
     */
    public boolean buyMachine(String machineName, Inventory inventory) {
        int price = machinePrices.getOrDefault(machineName, 0);
        if (inventory.getMoney() < price) {
            return false; // Not enough money to buy the machine
        }

        // Deduct money from inventory
        inventory.addMoney(-price);

        // Instantiate and add the correct machine type to inventory
        Machine machine;
        Point initialPosition = new Point(0, 0); // Default position; will be set upon placement

        switch (machineName) {
            case "Basic":
                machine = new HarvestMachine(initialPosition, "Basic", null);
                break;
            case "Fast":
                machine = new HarvestMachine(initialPosition, "Fast", null);
                break;
            case "XL":
                machine = new HarvestMachine(initialPosition, "XL", null);
                break;
            case "Versatile":
                machine = new HarvestMachine(initialPosition, "Versatile", null);
                break;
            case "Fragile":
                machine = new HarvestMachine(initialPosition, "Fragile", null);
                break;
            default:
                throw new IllegalArgumentException("Unknown machine type: " + machineName);
        }

        inventory.addMachine(machine);
        return true;
    }

    @Override
    public void render(Graphics g) {
        g.setColor(Color.ORANGE);
        g.fillRect(position.x * 50 + 10, position.y * 50 + 10, 30, 30);
        g.setColor(Color.BLACK);
        g.drawRect(position.x * 50 + 10, position.y * 50 + 10, 30, 30);
        g.drawString("M", position.x * 50 + 15, position.y * 50 + 30); // Label for market
    }
}
