package Entities.markets;

import javax.swing.*;
import java.awt.*;
import java.util.Map;
import inventory.Inventory;

public class MarketView extends JFrame {
    private final Market market;
    private final Inventory inventory;
    private final JTextArea marketText;

    public MarketView(Market market, Inventory inventory) {
        this.market = market;
        this.inventory = inventory;

        setTitle("Market");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 400);
        setLayout(new BorderLayout());

        marketText = new JTextArea();
        marketText.setEditable(false);
        updateMarketText();

        add(new JScrollPane(marketText), BorderLayout.CENTER);
        add(createTransactionPanel(), BorderLayout.SOUTH);

        setVisible(true);
    }

    private JPanel createTransactionPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 1));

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

        // Machine transaction panel
        JPanel machinePanel = new JPanel();
        JComboBox<String> machineDropdown = new JComboBox<>(market.getMachinePrices().keySet().toArray(new String[0]));
        JButton buyMachineButton = new JButton("Buy Machine");

        buyMachineButton.addActionListener(e -> handleMachineTransaction(machineDropdown.getSelectedItem().toString()));

        machinePanel.add(new JLabel("Machine:"));
        machinePanel.add(machineDropdown);
        machinePanel.add(buyMachineButton);

        panel.add(resourcePanel);
        panel.add(machinePanel);

        return panel;
    }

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
            } else {
                JOptionPane.showMessageDialog(this, "Transaction failed!");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid quantity!");
        }
    }

    private void handleMachineTransaction(String machineName) {
        boolean success = market.buyMachine(machineName, inventory);
        if (success) {
            JOptionPane.showMessageDialog(this, "Bought: " + machineName);
            updateMarketText();
        } else {
            JOptionPane.showMessageDialog(this, "Not enough money to buy " + machineName);
        }
    }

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
}
