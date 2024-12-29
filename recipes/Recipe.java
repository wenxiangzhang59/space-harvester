package recipes;

import java.util.Map;

public abstract class Recipe {
    private final Map<String, Integer> inputs;
    private final String output;
    private final int outputQuantity;

    public Recipe(Map<String, Integer> inputs, String output, int outputQuantity) {
        this.inputs = inputs;
        this.output = output;
        this.outputQuantity = outputQuantity;
    }

    public Map<String, Integer> getInputs() {
        return inputs;
    }

    public String getOutput() {
        return output;
    }

    public int getOutputQuantity() {
        return outputQuantity;
    }

    public abstract boolean isInstantaneous();

    public int getDuration() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getDuration'");
    }
}
