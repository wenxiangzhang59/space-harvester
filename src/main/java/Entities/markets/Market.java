package Entities.markets;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import java.util.HashMap;
import java.util.Map;

import Entities.Entity;
import Entities.machines.FactoryMachine;
import Entities.machines.HarvestMachine;
import Entities.machines.Machine;
import inventory.Inventory;

public class Market extends Entity {
    private final Map<String, Integer> resourcePrices; // Resource prices
    private final Map<String, Integer> machinePrices; // Machine prices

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

    public boolean sellResource(String resourceName, int quantity, Inventory inventory) {
        if (inventory.getResources().getOrDefault(resourceName, 0) < quantity) {
            return false; // Not enough resources
        }

        int totalPrice = resourcePrices.getOrDefault(resourceName, 0) * quantity;
        inventory.addMoney(totalPrice); // Add money to inventory
        inventory.addResource(resourceName, -quantity); // Deduct from inventory
        return true;
    }

    public boolean buyResource(String resourceName, int quantity, Inventory inventory) {
        int totalPrice = resourcePrices.getOrDefault(resourceName, 0) * quantity;
        if (inventory.getMoney() < totalPrice) {
            return false; // Not enough money
        }

        inventory.addMoney(-totalPrice); // Deduct money from inventory
        inventory.addResource(resourceName, quantity);
        return true;
    }

    public boolean buyMachine(String machineType, String machineSubtype, Inventory inventory) {
        // Validate price
        int price = machinePrices.getOrDefault(machineSubtype, 0);
        if (inventory.getMoney() < price) {
            System.out.println("Not enough money to buy " + machineSubtype + " " + machineType);
            return false;
        }

        // Deduct money and add machine to inventory
        Machine machine = createMachine(machineType, machineSubtype);
        if (machine == null) {
            System.out.println("Invalid machine type or subtype!");
            return false;
        }

        inventory.addMoney(-price); // Deduct money from inventory
        inventory.addMachine(machine);
        System.out.println("Successfully bought " + machineSubtype + " " + machineType);
        return true;
    }

    private Machine createMachine(String machineType, String machineSubtype) {
        switch (machineType) {
            case "HarvestMachine":
                return createHarvestMachine(machineSubtype);
            case "FactoryMachine":
                return createFactoryMachine(machineSubtype);
            default:
                return null; // Invalid machine type
        }
    }

    private HarvestMachine createHarvestMachine(String machineSubtype) {
        Point initialPosition = new Point(0, 0);
        switch (machineSubtype) {
            case "Basic":
                return new HarvestMachine(initialPosition, "Basic", null);
            case "Fast":
                return new HarvestMachine(initialPosition, "Fast", null);
            case "XL":
                return new HarvestMachine(initialPosition, "XL", null);
            case "Versatile":
                return new HarvestMachine(initialPosition, "Versatile", null);
            case "Fragile":
                return new HarvestMachine(initialPosition, "Fragile", null);
            default:
                return null; // Invalid subtype
        }
    }

    private FactoryMachine createFactoryMachine(String machineSubtype) {
        Point initialPosition = new Point(0, 0);
        switch (machineSubtype) {
            case "Basic":
                return new FactoryMachine(initialPosition, "Basic", null);
            case "Fast":
                return new FactoryMachine(initialPosition, "Fast", null);
            case "XL":
                return new FactoryMachine(initialPosition, "XL", null);
            case "Versatile":
                return new FactoryMachine(initialPosition, "Versatile", null);
            case "Fragile":
                return new FactoryMachine(initialPosition, "Fragile", null);
            default:
                return null; // Invalid subtype
        }
    }

    @Override
    public void render(Graphics g) {
        g.setColor(Color.ORANGE);
        g.fillRect(position.x * 50 + 10, position.y * 50 + 10, 30, 30);
        g.setColor(Color.BLACK);
        g.drawRect(position.x * 50 + 10, position.y * 50 + 10, 30, 30);
        g.drawString("M", position.x * 50 + 15, position.y * 50 + 30); // Label for market
    }

    @Override
    public String serialize() {
        // TODO Auto-generated method stub
        return null;
    }
}
