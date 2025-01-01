package Entities.machines;

import javax.swing.*;
import java.awt.*;
import java.util.Map;
import Entities.machines.FactoryMachine;

public class FactoryMachineView extends JFrame {
    private final FactoryMachine machine;

    public FactoryMachineView(FactoryMachine machine) {
        this.machine = machine;

        setTitle("Factory Machine View");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 400);
        setLayout(new BorderLayout());

        JTextArea machineDetails = new JTextArea();
        machineDetails.setEditable(false);
        updateMachineDetails(machineDetails);

        add(new JScrollPane(machineDetails), BorderLayout.CENTER);
        add(createControlPanel(), BorderLayout.SOUTH);

        setVisible(true);
    }

    private JPanel createControlPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 1));

        // Material Management Panel
        JPanel materialPanel = new JPanel();
        JTextField materialField = new JTextField(10);
        JTextField materialQuantityField = new JTextField(5);
        JButton addMaterialButton = new JButton("Add Material");

        addMaterialButton.addActionListener(e -> {
            String material = materialField.getText();
            try {
                int quantity = Integer.parseInt(materialQuantityField.getText());
                machine.addMaterial(material, quantity);
                JOptionPane.showMessageDialog(this, "Added material: " + material + " x" + quantity);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid quantity input.");
            }
        });

        materialPanel.add(new JLabel("Material:"));
        materialPanel.add(materialField);
        materialPanel.add(new JLabel("Quantity:"));
        materialPanel.add(materialQuantityField);
        materialPanel.add(addMaterialButton);

        // Output Retrieval Panel
        JPanel outputPanel = new JPanel();
        JTextField outputField = new JTextField(10);
        JTextField outputQuantityField = new JTextField(5);
        JButton retrieveOutputButton = new JButton("Retrieve Output");

        retrieveOutputButton.addActionListener(e -> {
            String output = outputField.getText();
            try {
                int quantity = Integer.parseInt(outputQuantityField.getText());
                machine.retrieveOutput(output, quantity);
                JOptionPane.showMessageDialog(this, "Retrieved output: " + output + " x" + quantity);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid quantity input.");
            }
        });

        outputPanel.add(new JLabel("Output:"));
        outputPanel.add(outputField);
        outputPanel.add(new JLabel("Quantity:"));
        outputPanel.add(outputQuantityField);
        outputPanel.add(retrieveOutputButton);

        panel.add(materialPanel);
        panel.add(outputPanel);

        return panel;
    }

    private void updateMachineDetails(JTextArea machineDetails) {
        StringBuilder details = new StringBuilder();

        details.append("Factory Machine Details:\n");
        details.append("Selected Recipe: ")
                .append(machine.getSelectedRecipe() != null ? machine.getSelectedRecipe().getOutput() : "None")
                .append("\n\n");

        details.append("Materials:\n");
        for (Map.Entry<String, Integer> entry : machine.getMaterials().entrySet()) {
            details.append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }

        details.append("\nOutputs:\n");
        for (Map.Entry<String, Integer> entry : machine.getOutputs().entrySet()) {
            details.append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }

        details.append("\nMax Capacity: ").append(machine.getMaxCapacity()).append("\n");
        details.append("Work Speed: ").append(machine.getSpeedMultiplier()).append("\n");
        details.append("Broken: ").append(machine.isBroken() ? "Yes" : "No").append("\n");

        machineDetails.setText(details.toString());
    }
}
