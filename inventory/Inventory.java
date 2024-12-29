package inventory;

import java.util.HashMap;
import java.util.Map;

import recipes.Recipe;

public class Inventory {
    private final Map<String, Integer> resources;
    private final Map<String, Integer> machines;

    public Inventory() {
        this.resources = new HashMap<>();
        this.machines = new HashMap<>();
    }

    public void addResource(String resourceName, int quantity) {
        resources.put(resourceName, resources.getOrDefault(resourceName, 0) + quantity);
    }

    public Map<String, Integer> getResources() {
        return resources;
    }

    public Map<String, Integer> getMachines() {
        return machines;
    }

    public boolean canApplyRecipe(Recipe recipe) {
        for (Map.Entry<String, Integer> entry : recipe.getInputs().entrySet()) {
            if (resources.getOrDefault(entry.getKey(), 0) < entry.getValue()) {
                return false;
            }
        }
        return true;
    }

    public void applyRecipe(Recipe recipe) {
        // Deduct inputs
        for (Map.Entry<String, Integer> entry : recipe.getInputs().entrySet()) {
            resources.put(entry.getKey(), resources.getOrDefault(entry.getKey(), 0) - entry.getValue());
        }
        // Add outputs
        addResource(recipe.getOutput(), recipe.getOutputQuantity());
    }

    public void addMoney(int totalPrice) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addMoney'");
    }

    public int getMoney() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getMoney'");
    }

    public void addMachine(String machineName, int i) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addMachine'");
    }
}
