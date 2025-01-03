package inventory;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;

import recipes.*;
import Entities.machines.Machine; // Ensure the correct package path for Machine

public class InventoryView extends JFrame {
    private final Inventory inventory;
    private final List<Recipe> recipes;
    private final JTextArea inventoryText;
    private final JComboBox<Recipe> recipeDropdown;
    private JTextArea recipeDetails; // Ensure this is initialized before usage

    public InventoryView(Inventory inventory, List<Recipe> recipes) {
        this.inventory = inventory;
        this.recipes = recipes;

        setTitle("Inventory");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 400);
        setLayout(new BorderLayout());

        // Initialize left panel for inventory display
        JPanel leftPanel = new JPanel(new BorderLayout());
        inventoryText = new JTextArea();
        inventoryText.setEditable(false);
        updateInventoryText();
        leftPanel.add(new JLabel("Inventory:"), BorderLayout.NORTH);
        leftPanel.add(new JScrollPane(inventoryText), BorderLayout.CENTER);

        // Initialize right panel for crafting interface
        JPanel rightPanel = new JPanel(new BorderLayout());

        // Initialize recipe dropdown
        recipeDropdown = new JComboBox<>();
        recipeDetails = new JTextArea(); // Properly initialize recipeDetails
        recipeDetails.setEditable(false);
        recipeDetails.setLineWrap(true);
        recipeDetails.setWrapStyleWord(true);
        updateRecipeDropdown();

        JPanel recipePanel = new JPanel(new BorderLayout());
        recipePanel.add(new JLabel("Select Recipe:"), BorderLayout.NORTH);
        recipePanel.add(recipeDropdown, BorderLayout.CENTER);
        recipePanel.add(new JScrollPane(recipeDetails), BorderLayout.SOUTH);

        // Initialize craft button
        JButton craftButton = new JButton("Craft");
        craftButton.addActionListener(e -> {
            Recipe selectedRecipe = (Recipe) recipeDropdown.getSelectedItem();
            if (selectedRecipe == null) {
                JOptionPane.showMessageDialog(this, "No recipe selected!");
                return;
            }

            if (!inventory.canApplyRecipe(selectedRecipe)) {
                JOptionPane.showMessageDialog(this, "Not enough resources to craft!");
                return;
            }

            if (selectedRecipe.isInstantaneous()) {
                inventory.applyRecipe(selectedRecipe);
                JOptionPane.showMessageDialog(this, "Crafted: " + selectedRecipe.getOutput());
                updateInventoryText();
                updateRecipeDropdown();
            } else {
                new Timer(selectedRecipe.getDuration(), evt -> {
                    inventory.applyRecipe(selectedRecipe);
                    JOptionPane.showMessageDialog(this, "Crafted: " + selectedRecipe.getOutput());
                    updateInventoryText();
                    updateRecipeDropdown();
                }).start();
            }
        });

        rightPanel.add(recipePanel, BorderLayout.CENTER);
        rightPanel.add(craftButton, BorderLayout.SOUTH);

        // Use JSplitPane to divide the UI into inventory (left) and crafting (right)
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, rightPanel);
        splitPane.setDividerLocation(300); // Set initial divider position
        add(splitPane, BorderLayout.CENTER);

        setVisible(true);
    }

    /**
     * Updates the inventory display with the latest data.
     */
    private void updateInventoryText() {
        StringBuilder sb = new StringBuilder("Resources:\n");
        for (Map.Entry<String, Integer> entry : inventory.getResources().entrySet()) {
            sb.append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }

        sb.append("\nMachines:\n");
        List<Machine> machines = inventory.getMachines(); // Assuming machines is a List<Machine>
        if (machines.isEmpty()) {
            sb.append("No machines in inventory.\n");
        } else {
            int index = 1;
            for (Machine machine : machines) {
                sb.append(index).append(". ")
                        .append(machine.toString()) // Using the overridden toString method in Machine
                        .append("\n");
                index++;
            }
        }

        inventoryText.setText(sb.toString());
    }

    /**
     * Updates the recipe dropdown to only display recipes that can be completed.
     */
    private void updateRecipeDropdown() {
        recipeDropdown.removeAllItems();
        for (Recipe recipe : recipes) {
            recipeDropdown.addItem(recipe);
        }
        recipeDropdown.setRenderer(new RecipeRenderer());
        recipeDropdown.addActionListener(e -> updateRecipeDetails());
        updateRecipeDetails();
    }

    /**
     * Updates the recipe details text area when a recipe is selected.
     */
    private void updateRecipeDetails() {
        Recipe selectedRecipe = (Recipe) recipeDropdown.getSelectedItem();
        if (selectedRecipe == null)
            return;

        StringBuilder details = new StringBuilder("Recipe Details:\n");
        for (Map.Entry<String, Integer> entry : selectedRecipe.getInputs().entrySet()) {
            details.append("- ").append(entry.getValue()).append(" x ").append(entry.getKey()).append("\n");
        }
        details.append("\nOutput:\n");
        details.append(selectedRecipe.getOutputQuantity()).append(" x ").append(selectedRecipe.getOutput());

        recipeDetails.setText(details.toString());
    }

    /**
     * Custom renderer for highlighting available recipes.
     */
    private class RecipeRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected,
                boolean cellHasFocus) {
            JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            Recipe recipe = (Recipe) value;

            label.setText(recipe.getOutput()); // Display the recipe output name
            if (inventory.canApplyRecipe(recipe)) {
                label.setForeground(Color.BLACK); // Highlight available recipes
            } else {
                label.setForeground(Color.GRAY); // Dim unavailable recipes
            }
            return label;
        }
    }
}
