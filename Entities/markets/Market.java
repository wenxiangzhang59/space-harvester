package Entities.markets;

import java.awt.Graphics;
import java.awt.Point;
import java.util.HashMap;
import java.util.Map;

import Entities.Entity;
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
        machinePrices.put("Basic Machine", 100);
        machinePrices.put("Fast Machine", 150);
        machinePrices.put("XL Machine", 200);
        machinePrices.put("Versatile Machine", 180);
        machinePrices.put("Fragile Machine", 50);
    }

    public Map<String, Integer> getResourcePrices() {
        return resourcePrices;
    }

    public Map<String, Integer> getMachinePrices() {
        return machinePrices;
    }

    public boolean sellResource(String resourceName, int quantity, Inventory inventory) {
        if (inventory.getResources().getOrDefault(resourceName, 0) < quantity) {
            return false;
        }

        int totalPrice = resourcePrices.getOrDefault(resourceName, 0) * quantity;
        inventory.addMoney(totalPrice);
        inventory.addResource(resourceName, -quantity);
        return true;
    }

    @Override
    public void render(Graphics g) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'render'");
    }
}
