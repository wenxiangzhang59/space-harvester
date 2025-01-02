package recipes;

import java.util.Map;

import interfaces.Serializable;

public abstract class Recipe implements Serializable {
    protected static int recipeCount = 0;

    private final Map<String, Integer> inputs;
    private final String output;
    private final int outputQuantity;

    private final int index; // counter of how many Recipes have been made.

    public Recipe(Map<String, Integer> inputs, String output, int outputQuantity) {
        this.inputs = inputs;
        this.output = output;
        this.outputQuantity = outputQuantity;

        // Assign a unique index and increment the counter
        this.index = Recipe.recipeCount++;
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

    @Override
    public String toString() {
        StringBuilder inputDetails = new StringBuilder();
        for (Map.Entry<String, Integer> entry : inputs.entrySet()) {
            inputDetails.append(entry.getKey()).append(": ").append(entry.getValue()).append(" ");
        }

        return "Recipe{" +
                "inputs={" + inputDetails.toString().trim() + "}, " +
                "output='" + output + '\'' +
                ", outputQuantity=" + outputQuantity +
                ", isInstantaneous=" + isInstantaneous() +
                '}';
    }

    @Override
    public String serialize() {
        return "Recipe,Index," + index;
    }

}
