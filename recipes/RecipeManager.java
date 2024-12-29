package recipes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RecipeManager {
    public static List<Recipe> createRecipes() {
        List<Recipe> recipes = new ArrayList<>();

        // Instantaneous recipes
        Map<String, Integer> oreToBrick = new HashMap<>();
        oreToBrick.put("Ore", 1);
        oreToBrick.put("Energy", 1);
        recipes.add(new InstantaneousRecipe(oreToBrick, "Ore Brick", 1));

        Map<String, Integer> metalToBrick = new HashMap<>();
        metalToBrick.put("Metal", 1);
        metalToBrick.put("Energy", 1);
        recipes.add(new InstantaneousRecipe(metalToBrick, "Metal Brick", 1));

        // Temporized recipes
        Map<String, Integer> alloyInputs = new HashMap<>();
        alloyInputs.put("Ore Brick", 1);
        alloyInputs.put("Metal Brick", 1);
        alloyInputs.put("Energy", 5);
        recipes.add(new TemporizedRecipe(alloyInputs, "Alloy", 1, 3000));

        return recipes;
    }
}
