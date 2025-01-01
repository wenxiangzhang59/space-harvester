package recipes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RecipeManager {
    private static final List<Recipe> availableRecipes = new ArrayList<>();

    static {
        // Instantaneous recipes
        Map<String, Integer> oreToBrick = new HashMap<>();
        oreToBrick.put("Ore", 1);
        oreToBrick.put("Energy", 1);
        availableRecipes.add(new InstantaneousRecipe(oreToBrick, "Ore Brick", 1));

        Map<String, Integer> metalToBrick = new HashMap<>();
        metalToBrick.put("Metal", 1);
        metalToBrick.put("Energy", 1);
        availableRecipes.add(new InstantaneousRecipe(metalToBrick, "Metal Brick", 1));

        // Temporized recipes
        Map<String, Integer> alloyInputs = new HashMap<>();
        alloyInputs.put("Ore Brick", 1);
        alloyInputs.put("Metal Brick", 1);
        alloyInputs.put("Energy", 5);
        availableRecipes.add(new TemporizedRecipe(alloyInputs, "Alloy", 1, 3000));
    }

    public static List<Recipe> getAvailableRecipes() {
        return new ArrayList<>(availableRecipes); // Return a copy to ensure immutability
    }

    public static void addRecipe(Recipe recipe) {
        availableRecipes.add(recipe);
    }

    public static void removeRecipe(Recipe recipe) {
        availableRecipes.remove(recipe);
    }
}
