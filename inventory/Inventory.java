package inventory;

import java.util.HashMap;
import java.util.Map;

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
}
