package recipes;

import java.util.Map;

public class InstantaneousRecipe extends Recipe{
    public InstantaneousRecipe(Map<String, Integer> inputs, String output, int outputQuantity) {
        super(inputs, output, outputQuantity);
    }

    @Override
    public boolean isInstantaneous() {
        return true;
    }
}
