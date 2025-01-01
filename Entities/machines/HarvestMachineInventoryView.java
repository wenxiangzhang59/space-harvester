package Entities.machines;

import javax.swing.*;

import Entities.Resource;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

public class HarvestMachineInventoryView extends JFrame {
    private final HarvestMachine machine;

    public HarvestMachineInventoryView(HarvestMachine machine) {
        this.machine = machine;

        setTitle("Machine Inventory");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(400, 300);
        setLayout(new BorderLayout());

        // Add a header panel for resource type
        JPanel headerPanel = new JPanel();
        JLabel headerLabel = new JLabel("Collected Resource Types:"
                + ((Resource) machine.getModel().getGrid().getEntityAt(machine.getTargetResourcePosition()))
                        .getInventoryName());
        headerLabel.setFont(new Font("Arial", Font.BOLD, 14));
        headerPanel.add(headerLabel);
        add(headerPanel, BorderLayout.NORTH);

        JTextArea inventoryText = new JTextArea();
        inventoryText.setEditable(false);
        updateInventoryText(inventoryText);

        add(new JScrollPane(inventoryText), BorderLayout.CENTER);

        // Add buttons for interactions
        JPanel buttonPanel = new JPanel();
        JButton retrieveButton = new JButton("Retrieve Resources");
        JButton closeButton = new JButton("Close");

        // Retrieve resources from the machine
        retrieveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                retrieveResources();
                updateInventoryText(inventoryText);
            }
        });

        // Close the inventory view
        closeButton.addActionListener(e -> dispose());

        buttonPanel.add(retrieveButton);
        buttonPanel.add(closeButton);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    /**
     * Updates the inventory text display for the machine.
     */
    private void updateInventoryText(JTextArea inventoryText) {
        StringBuilder sb = new StringBuilder("Machine Inventory:\n");
        for (Map.Entry<String, Integer> entry : machine.getInventory().entrySet()) {
            sb.append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }

        sb.append("\nMax Capacity: ").append(machine.getMaxCapacity());
        sb.append("\nTarget Resource: ").append(machine.getTargetResourcePosition() != null
                ? machine.getTargetResourcePosition()
                : "None");
        inventoryText.setText(sb.toString());
    }

    /**
     * Transfers resources from the machine to the player's inventory.
     */
    private void retrieveResources() {
        Map<String, Integer> machineInventory = machine.getInventory();
        if (machineInventory.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No resources in machine!");
            return;
        }

        for (Map.Entry<String, Integer> entry : machineInventory.entrySet()) {
            String resourceName = entry.getKey();
            int quantity = entry.getValue();

            // Transfer resources to player's inventory (machine is already bound to model)
            machine.getModel().getPlayer().getInventory().addResource(resourceName, quantity);
        }

        // Clear the machine's inventory after transfer
        machineInventory.clear();
        JOptionPane.showMessageDialog(this, "All resources retrieved from the machine!");
    }
}
