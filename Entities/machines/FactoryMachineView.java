package Entities.machines;

import javax.swing.*;

import Entities.machines.FactoryMachine;
import Entities.machines.Machine;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

public class FactoryMachineView extends JFrame {
    private final FactoryMachine factoryMachine;
    private final JTextArea machineInfoText; // Displays machine information
    private final JComboBox<String> resourceDropdown; // Dropdown for resource selection
    private final JTextField quantityField; // Input field for quantity
    private final JButton addResourceButton; // Button to add resources
    private final JButton collectProductButton; // Button to collect synthesized products

    public FactoryMachineView(FactoryMachine factoryMachine) {
        this.factoryMachine = factoryMachine;

        setTitle("Factory Machine");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 400);
        setLayout(new BorderLayout());

        // Machine information display
        machineInfoText = new JTextArea();
        machineInfoText.setEditable(false);
        updateMachineInfo();
        add(new JScrollPane(machineInfoText), BorderLayout.CENTER);

        // Interaction panel
        JPanel interactionPanel = new JPanel();
        interactionPanel.setLayout(new GridLayout(3, 1));

        // Resource addition panel
        JPanel resourcePanel = new JPanel();
        resourceDropdown = new JComboBox<>(
                factoryMachine.getSelectedRecipe().getInputs().keySet().toArray(new String[0]));
        quantityField = new JTextField(5);
        addResourceButton = new JButton("Add Resource");

        addResourceButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleAddResource();
            }
        });

        resourcePanel.add(new JLabel("Resource:"));
        resourcePanel.add(resourceDropdown);
        resourcePanel.add(new JLabel("Quantity:"));
        resourcePanel.add(quantityField);
        resourcePanel.add(addResourceButton);

        // Product collection panel
        JPanel productPanel = new JPanel();
        collectProductButton = new JButton("Collect Product");

        collectProductButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleCollectProduct();
            }
        });

        productPanel.add(collectProductButton);

        interactionPanel.add(resourcePanel);
        interactionPanel.add(productPanel);

        add(interactionPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    /**
     * Updates the machine information display.
     */
    private void updateMachineInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append("Factory Machine Info:\n");
        sb.append("Selected Recipe: ").append(factoryMachine.getSelectedRecipe().toString()).append("\n");
        sb.append("Current Resources:\n");

        for (Map.Entry<String, Integer> entry : factoryMachine.getMaterials().entrySet()) {
            sb.append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }

        sb.append("Current OutPut:\n");
        for (Map.Entry<String, Integer> entry : factoryMachine.getOutputs().entrySet()) {
            sb.append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }

        sb.append("\nStatus: ").append(factoryMachine.canCraft() ? "Working" : "Idle");
        machineInfoText.setText(sb.toString());
    }

    /**
     * Handles adding resources to the factory machine.
     */
    private void handleAddResource() {
        try {
            String selectedResource = (String) resourceDropdown.getSelectedItem();
            int quantity = Integer.parseInt(quantityField.getText());

            boolean success = factoryMachine.addMaterial(selectedResource, quantity);
            if (success) {
                JOptionPane.showMessageDialog(this, "Successfully added " + quantity + " " + selectedResource);
                updateMachineInfo();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Failed to add resource. Check if it's valid or if there's enough space.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid quantity. Please enter a valid number.");
        }
    }

    /**
     * Handles collecting synthesized products from the factory machine.
     */
    private void handleCollectProduct() {
        boolean success = factoryMachine.retrieveAllOutput();
        if (success) {
            JOptionPane.showMessageDialog(this, "Successfully collected synthesized products.");
            updateMachineInfo();
        } else {
            JOptionPane.showMessageDialog(this, "No products available to collect.");
        }
    }
}
