package inventory;

import java.awt.BorderLayout;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class InventoryView extends JFrame{
    private final Inventory inventory;
    public InventoryView(Inventory inventory) {
        this.inventory = inventory;

        setTitle("Inventory"); 
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(300, 400);
        setLayout(new BorderLayout());

        JTextArea inventoryText = new JTextArea();
        inventoryText.setEditable(false);
        updateInventoryText(inventoryText);

        add(new JScrollPane(inventoryText), BorderLayout.CENTER);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
        add(closeButton, BorderLayout.SOUTH);

        setVisible(true);
    }


    private void updateInventoryText(JTextArea inventoryText) {
        StringBuilder sb = new StringBuilder("Resources:\n");
        for (Map.Entry<String, Integer> entry : inventory.getResources().entrySet()) {
            sb.append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }

        sb.append("\nMachines:\n");
        for (Map.Entry<String, Integer> entry : inventory.getMachines().entrySet()) {
            sb.append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }

        inventoryText.setText(sb.toString());
    }
}
