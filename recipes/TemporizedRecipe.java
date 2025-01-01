package recipes;

import java.util.Map;

public class TemporizedRecipe extends Recipe{
    private final int duration;

    public TemporizedRecipe(Map<String, Integer> inputs, String output, int outputQuantity, int duration) {
        super(inputs, output, outputQuantity);
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    @Override
    public boolean isInstantaneous() {
        return false;
    }
}
