package Entities.machines;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

import core.GameModel;
import recipes.Recipe;

public class FactoryMachine extends Machine {
    private Recipe selectedRecipe; // The recipe to be crafted
    private final Map<String, Integer> materials; // Materials currently stored in the machine
    private final Map<String, Integer> outputs; // Outputs stored in the machine

    public FactoryMachine(Point position, String type, GameModel model) {
        super(position, type, model);

        this.speedMultiplier = getSpeedMultiplier();
        this.maxCapacity = getMaxCapacity();
        this.isFragile = isFragile();
        this.materials = new HashMap<>();
        this.outputs = new HashMap<>();
        this.progress = 0;
    }

    public Recipe getSelectedRecipe() {
        return selectedRecipe;
    }

    public void setSelectedRecipe(Recipe selectedRecipe) {
        this.selectedRecipe = selectedRecipe;
    }

    public Map<String, Integer> getMaterials() {
        return materials;
    }

    public Map<String, Integer> getOutputs() {
        return outputs;
    }

    @Override
    public void performAction() {
        if (isBroken || selectedRecipe == null || getCurrentCapacity() > this.maxCapacity)
            return;

        // Check if enough materials are present for the recipe
        for (Map.Entry<String, Integer> entry : selectedRecipe.getInputs().entrySet()) {
            if (materials.getOrDefault(entry.getKey(), 0) < entry.getValue()) {
                return; // Not enough materials
            }
        }

        // Increment progress
        progress += 10 * this.speedMultiplier;

        // Check if recipe is complete
        if (progress >= 100) {
            progress = 0;

            // Consume materials
            for (Map.Entry<String, Integer> entry : selectedRecipe.getInputs().entrySet()) {
                materials.put(entry.getKey(), materials.getOrDefault(entry.getKey(), 0) - entry.getValue());
            }

            // Add output to the machine's inventory
            String output = selectedRecipe.getOutput();
            int quantity = selectedRecipe.getOutputQuantity();
            outputs.put(output, outputs.getOrDefault(output, 0) + quantity);
        }
    }

    public void addMaterial(String material, int quantity) {
        int current = materials.getOrDefault(material, 0);
        if (current + quantity <= maxCapacity) {
            materials.put(material, current + quantity);
        }
    }

    public void retrieveOutput(String output, int quantity) {
        int current = outputs.getOrDefault(output, 0);
        if (current >= quantity) {
            outputs.put(output, current - quantity);
        }
    }

    @Override
    public void render(Graphics g) {
        g.setColor(isBroken ? Color.RED : Color.GREEN);
        g.fillRect(position.x * 50 + 10, position.y * 50 + 10, 30, 30);

        g.setColor(Color.BLACK);
        g.drawRect(position.x * 50 + 10, position.y * 50 + 10, 30, 30);
        g.drawString("F", position.x * 50 + 15, position.y * 50 + 30); // "F" for Factory
    }
}
