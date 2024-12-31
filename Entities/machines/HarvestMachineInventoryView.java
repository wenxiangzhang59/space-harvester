package Entities.machines;

import java.awt.BorderLayout;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class HarvestMachineInventoryView extends JFrame {
    private final HarvestMachine machine;

    public HarvestMachineInventoryView(HarvestMachine machine) {
        this.machine = machine;

        setTitle("Machine Inventory");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(400, 300);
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
        StringBuilder sb = new StringBuilder("Machine Inventory:\n");
        for (Map.Entry<String, Integer> entry : machine.getInventory().entrySet()) {
            sb.append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }

        sb.append("\nCurrent Capacity: ").append(machine.getCurrentCapacity());
        sb.append(" / ").append(machine.getMaxCapacity());
        sb.append("\nTarget Resource: ").append(machine.getTargetResourcePosition() != null
                ? machine.getTargetResourcePosition()
                : "None");
        inventoryText.setText(sb.toString());
    }
}
