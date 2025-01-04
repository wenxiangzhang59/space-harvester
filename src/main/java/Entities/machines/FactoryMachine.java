package Entities.machines;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

import core.GameModel;
import recipes.Recipe;
import recipes.RecipeManager;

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

    public void setSelectedRecipe(int recipeIndex) {
        this.selectedRecipe = RecipeManager.getAvailableRecipes().get(recipeIndex);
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
        if (!canCraft()) {
            return;
        }
        // Increment progress
        progress += this.BaseSpeed * this.speedMultiplier;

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

    public boolean canCraft() {
        if (isBroken() || getCurrentCapacity() > maxCapacity) {
            return false; // Machine is broken or full
        }

        for (Map.Entry<String, Integer> entry : selectedRecipe.getInputs().entrySet()) {
            if (materials.getOrDefault(entry.getKey(), 0) < entry.getValue()) {
                return false; // Not enough materials
            }
        }

        return true;
    }

    public boolean addMaterial(String material, int quantity) {
        int current = materials.getOrDefault(material, 0);
        if (current + quantity <= maxCapacity
                && quantity <= getModel().getPlayer().getInventory().getResource(material)) {
            getModel().getPlayer().getInventory().addResource(material, -quantity);
            materials.put(material, current + quantity);
            return true;
        }

        return false;
    }

    public boolean retrieveOutput(int quantity) {
        String output = selectedRecipe.getOutput();
        int current = outputs.getOrDefault(output, 0);
        if (current >= 1) {
            outputs.put(output, current - quantity);
            return true;
        }
        return false;
    }

    public boolean retrieveAllOutput() {
        String output = selectedRecipe.getOutput();
        int current = outputs.getOrDefault(output, 0);
        if (current >= 1) {
            getModel().getPlayer().getInventory().addResource(output, current);
            outputs.put(output, 0);
            return true;
        }
        return false;
    }

    @Override
    public void render(Graphics g) {
        g.setColor(isBroken ? Color.RED : Color.GREEN);
        g.fillRect(position.x * 50 + 10, position.y * 50 + 10, 30, 30);

        g.setColor(Color.BLACK);
        g.drawRect(position.x * 50 + 10, position.y * 50 + 10, 30, 30);
        g.drawString("F", position.x * 50 + 15, position.y * 50 + 30); // "F" for Factory
    }

    @Override
    public String serialize() {
        StringBuilder sb = new StringBuilder();

        // Serialize position and machine type
        sb.append("FactoryMachine,");
        sb.append(position.x).append(",").append(position.y).append(",").append(getMachineType()).append(",");

        // Serialize selected recipe
        sb.append("SelectedRecipe,");
        if (selectedRecipe != null) {
            sb.append(selectedRecipe.serialize()).append(",");
        } else {
            sb.append("null,");
        }

        // Serialize materials
        sb.append("Materials,[");
        for (Map.Entry<String, Integer> entry : materials.entrySet()) {
            sb.append(entry.getKey()).append(":").append(entry.getValue()).append(";");
        }
        if (!inventory.isEmpty()) {
            sb.setLength(sb.length() - 1); // Remove the trailing comma
        }
        sb.append("],");

        // Serialize outputs
        sb.append("Outputs,[");
        for (Map.Entry<String, Integer> entry : outputs.entrySet()) {
            sb.append(entry.getKey()).append(":").append(entry.getValue()).append(";");
        }
        if (!inventory.isEmpty()) {
            sb.setLength(sb.length() - 1); // Remove the trailing comma
        }
        sb.append("],");

        return sb.toString();
    }

}
