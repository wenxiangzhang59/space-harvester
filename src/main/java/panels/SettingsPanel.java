package panels;

import core.GlobalSetting;

import javax.swing.*;
import java.awt.*;

public class SettingsPanel extends JFrame {

    public SettingsPanel() {
        initialize();
    }

    private void initialize() {
        setTitle("Game Settings");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(400, 300);
        setLayout(new GridLayout(4, 2, 10, 10)); // Use a grid layout for simplicity
        setLocationRelativeTo(null); // Center the window on the screen

        // Create components for settings
        JLabel speedLabel = new JLabel("Base Speed:");
        JSpinner speedSpinner = new JSpinner(new SpinnerNumberModel(GlobalSetting.baseSpeed, 1, 10, 1)); // Use the
                                                                                                         // current
                                                                                                         // static value

        JLabel gridLabel = new JLabel("Show Grid:");
        JCheckBox gridCheckBox = new JCheckBox();
        gridCheckBox.setSelected(GlobalSetting.showGrid); // Use the current static value

        JLabel moneyLabel = new JLabel("Initial Player Money:");
        JSpinner moneySpinner = new JSpinner(new SpinnerNumberModel(GlobalSetting.initialPlayerMoney, 0, 10000, 100)); // Use
                                                                                                                       // the
                                                                                                                       // current
                                                                                                                       // static
                                                                                                                       // value

        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(e -> {
            // Update global static settings
            GlobalSetting.baseSpeed = (Integer) speedSpinner.getValue();
            GlobalSetting.showGrid = gridCheckBox.isSelected();
            GlobalSetting.initialPlayerMoney = (Integer) moneySpinner.getValue();

            JOptionPane.showMessageDialog(this, "Settings saved successfully!");
            dispose(); // Close the settings window
        });

        // Add components to the frame
        add(speedLabel);
        add(speedSpinner);
        add(gridLabel);
        add(gridCheckBox);
        add(moneyLabel);
        add(moneySpinner);
        add(new JLabel()); // Empty label for spacing
        add(saveButton);

        setVisible(true);
    }
}
