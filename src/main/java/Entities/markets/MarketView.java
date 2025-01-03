package Entities.markets;

import javax.swing.*;

import Entities.machines.Machine;

import java.awt.*;
import java.util.Map;
import inventory.Inventory;
import java.util.List;

public class MarketView extends JFrame {
    private final Market market;
    private final Inventory inventory;
    private final JTextArea marketText; // Displays market information
    private final JTextArea playerResourcesText; // Displays player's resources

    public MarketView(Market market, Inventory inventory) {
        this.market = market;
        this.inventory = inventory;

        setTitle("Market");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(800, 400); // Adjust size to accommodate both panels
        setLayout(new BorderLayout());

        marketText = new JTextArea();
        marketText.setEditable(false);
        updateMarketText();

        playerResourcesText = new JTextArea();
        playerResourcesText.setEditable(false);
        updatePlayerResourcesText();

        // Split panel for market info and player's resources
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, new JScrollPane(marketText),
                new JScrollPane(playerResourcesText));
        splitPane.setDividerLocation(400); // Set initial split position

        add(splitPane, BorderLayout.CENTER);
        add(createTransactionPanel(), BorderLayout.SOUTH);

        setVisible(true);
    }

    /**
     * Creates the transaction panel for buying/selling resources and machines.
     */
    private JPanel createTransactionPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1));

        // Resource transaction panel
        JPanel resourcePanel = new JPanel();
        JComboBox<String> resourceDropdown = new JComboBox<>(
                market.getResourcePrices().keySet().toArray(new String[0]));
        JTextField quantityField = new JTextField(5);
        JButton buyResourceButton = new JButton("Buy Resource");
        JButton sellResourceButton = new JButton("Sell Resource");

        buyResourceButton
                .addActionListener(e -> handleResourceTransaction(resourceDropdown.getSelectedItem().toString(),
                        quantityField.getText(), true));
        sellResourceButton
                .addActionListener(e -> handleResourceTransaction(resourceDropdown.getSelectedItem().toString(),
                        quantityField.getText(), false));

        resourcePanel.add(new JLabel("Resource:"));
        resourcePanel.add(resourceDropdown);
        resourcePanel.add(new JLabel("Quantity:"));
        resourcePanel.add(quantityField);
        resourcePanel.add(buyResourceButton);
        resourcePanel.add(sellResourceButton);

        // Machine type selection panel
        JPanel machineTypePanel = new JPanel();
        JComboBox<String> machineTypeDropdown = new JComboBox<>(new String[] { "HarvestMachine", "FactoryMachine" });
        JComboBox<String> machineSubtypeDropdown = new JComboBox<>(
                market.getMachinePrices().keySet().toArray(new String[0]));
        JButton buyMachineButton = new JButton("Buy Machine");

        buyMachineButton.addActionListener(e -> handleMachineTransaction(
                machineTypeDropdown.getSelectedItem().toString(),
                machineSubtypeDropdown.getSelectedItem().toString()));

        machineTypePanel.add(new JLabel("Machine Type:"));
        machineTypePanel.add(machineTypeDropdown);
        machineTypePanel.add(new JLabel("Machine Subtype:"));
        machineTypePanel.add(machineSubtypeDropdown);
        machineTypePanel.add(buyMachineButton);

        panel.add(resourcePanel);
        panel.add(machineTypePanel);

        return panel;
    }

    /**
     * Handles resource transactions (buy/sell).
     */
    private void handleResourceTransaction(String resourceName, String quantityText, boolean isBuying) {
        try {
            int quantity = Integer.parseInt(quantityText);
            boolean success = isBuying
                    ? market.buyResource(resourceName, quantity, inventory)
                    : market.sellResource(resourceName, quantity, inventory);

            if (success) {
                JOptionPane.showMessageDialog(this,
                        (isBuying ? "Bought" : "Sold") + " " + quantity + " " + resourceName);
                updateMarketText();
                updatePlayerResourcesText();
            } else {
                JOptionPane.showMessageDialog(this, "Transaction failed!");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid quantity!");
        }
    }

    /**
     * Handles machine transactions (buy).
     */
    private void handleMachineTransaction(String machineType, String machineSubtype) {
        boolean success = market.buyMachine(machineType, machineSubtype, inventory);
        if (success) {
            JOptionPane.showMessageDialog(this, "Bought: " + machineSubtype + " " + machineType);
            updateMarketText();
            updatePlayerResourcesText();
        } else {
            JOptionPane.showMessageDialog(this, "Not enough money to buy " + machineSubtype + " " + machineType);
        }
    }

    /**
     * Updates the market information display.
     */
    private void updateMarketText() {
        StringBuilder sb = new StringBuilder("Player Money: " + inventory.getMoney() + "\n\nResources for Sale:\n");
        for (var entry : market.getResourcePrices().entrySet()) {
            sb.append(entry.getKey()).append(": ").append(entry.getValue()).append(" per unit\n");
        }

        sb.append("\nMachines for Sale:\n");
        for (var entry : market.getMachinePrices().entrySet()) {
            sb.append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }

        marketText.setText(sb.toString());
    }

    /**
     * Updates the player's resources and machines display.
     */
    private void updatePlayerResourcesText() {
        StringBuilder sb = new StringBuilder("Player Resources:\n");

        // Display player's resources
        for (Map.Entry<String, Integer> entry : inventory.getResources().entrySet()) {
            sb.append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }

        sb.append("\nPlayer Machines:\n");

        // Display player's machines using the toString() method
        List<Machine> machines = inventory.getMachines(); // Assuming machines is a List<Machine>
        if (machines.isEmpty()) {
            sb.append("No machines in inventory.\n");
        } else {
            int index = 1;
            for (Machine machine : machines) {
                sb.append(index).append(". ").append(machine).append("\n"); // Calls the toString() method
                index++;
            }
        }

        playerResourcesText.setText(sb.toString());
    }
}
