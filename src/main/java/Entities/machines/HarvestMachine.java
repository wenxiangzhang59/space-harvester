package Entities.machines;

import java.awt.*;
import java.util.Map;

import Entities.Resource;
import core.GameModel;

public class HarvestMachine extends Machine {
    private Point targetResourcePosition; // The position of the target resource

    public HarvestMachine(Point position, String type, GameModel model) {
        super(position, type, model);
        this.targetResourcePosition = null; // Initially, no resource is targeted

        this.speedMultiplier = getSpeedMultiplier();
        this.maxCapacity = getMaxCapacity();
        this.isFragile = isFragile();
    }

    public Point getTargetResourcePosition() {
        return targetResourcePosition;
    }

    public void setTargetResourcePosition(Point targetResourcePosition) {
        this.targetResourcePosition = targetResourcePosition;
    }

    // TODO: Can be Ameliorated
    public void performAction() {
        if (targetResourcePosition == null) {
            System.out.println("No target resource selected for the machine at ");
            return;
        }

        // Access the grid to get the resource
        Resource resource = (Resource) model.getGrid().getEntityAt(targetResourcePosition);
        if (getCurrentCapacity() >= maxCapacity || isBroken()) {
            resource.stopCollection();
            System.out.println("Machine is full or broken at " + position);
            return;
        }

        System.out.println("Machine is harvesting resource at " + targetResourcePosition);
        progress += this.BaseSpeed * speedMultiplier;
        if (progress >= harvestTime) {
            progress = 0;
            resource.startCollection();
            inventory.put(resource.getInventoryName(),
                    inventory.getOrDefault(resource.getInventoryName(), 0) + 1);

            System.out.println("Harvested resource: " + resource.getInventoryName() + " at " + targetResourcePosition);
        }

    }

    @Override
    public void render(Graphics g) {
        g.setColor(isBroken ? Color.RED : Color.GREEN);
        g.fillRect(position.x * 50 + 10, position.y * 50 + 10, 30, 30);

        g.setColor(Color.BLACK);
        g.drawRect(position.x * 50 + 10, position.y * 50 + 10, 30, 30);
        g.drawString("H", position.x * 50 + 15, position.y * 50 + 30); // Label for the machine
    }

    @Override
    public String serialize() {
        StringBuilder sb = new StringBuilder();
        sb.append("HarvestMachine,");
        sb.append(position.x).append(",").append(position.y).append(","); // Position
        sb.append(targetResourcePosition != null ? targetResourcePosition.x + "," + targetResourcePosition.y : "null")
                .append(","); // Target resource position
        sb.append(getMachineType()).append(","); // Machine type

        // Add inventory information
        sb.append("Inventory,[");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            sb.append(entry.getKey()).append(":").append(entry.getValue()).append(";");
        }
        if (!inventory.isEmpty()) {
            sb.setLength(sb.length() - 1); // Remove the trailing comma
        }
        sb.append("],");

        return sb.toString();
    }
}
