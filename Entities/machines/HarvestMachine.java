package Entities.machines;

import java.awt.*;

import Entities.Resource;
import core.GameModel;

public class HarvestMachine extends Machine {
    private Point targetResourcePosition; // The position of the target resource

    public HarvestMachine(Point position, String type, GameModel model) {
        super(position, type, model);
        this.targetResourcePosition = null; // Initially, no resource is targeted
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
            return;
        }

        // Access the grid to get the resource
        Resource resource = (Resource) model.getGrid().getEntityAt(targetResourcePosition);
        if (getCurrentCapacity() >= maxCapacity || isBroken()) {
            resource.stopCollection();
            return;
        }
        progress += 1;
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
}
