package recipes;

import java.util.Map;

import interfaces.Serializable;

public abstract class Recipe implements Serializable {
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

    public String serialize() {
        StringBuilder sb = new StringBuilder();
        sb.append("Recipe,");

        // Serialize inputs
        sb.append("Inputs:[");
        for (Map.Entry<String, Integer> entry : inputs.entrySet()) {
            sb.append(entry.getKey()).append(":").append(entry.getValue()).append(",");
        }
        if (!inputs.isEmpty()) {
            sb.setLength(sb.length() - 1); // Remove trailing comma
        }
        sb.append("],");

        // Serialize output
        sb.append("Output:").append(output).append(",")
                .append("OutputQuantity:").append(outputQuantity).append(",")
                .append("IsInstantaneous:").append(isInstantaneous());

        return sb.toString();
    }

}
