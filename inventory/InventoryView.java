package inventory;

import java.awt.BorderLayout;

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

    }
}
