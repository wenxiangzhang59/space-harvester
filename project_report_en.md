# Project Report for Space Harvester Game

## 1. Introduction

The objective of this project was to develop a game following the Model-View-Controller (MVC) design principle, ensuring a clear separation of the game’s logic, rendering, and user interactions. The report provides a detailed explanation of the implemented features, challenges encountered, and potential extensions. The game integrates core mechanics such as resource gathering, crafting, trading, and managing machines, aiming to create an engaging gameplay experience while maintaining modularity and scalability.

## 2. Implemented Features

### 2.1 Game Framework: MVC Architecture

To establish a robust framework for the game:

- **GameModel**, **GameView**, and **GameController** were created as the core components of the MVC pattern.
- This separation ensures that the game logic (Model), rendering (View), and user inputs (Controller) remain independent, improving maintainability and scalability.
- **GameModel** handles the core state of the game, including the grid, entities, player states, and resource interactions.
- **GameView** focuses on rendering visual components like the grid, entities, and UI, ensuring all visual elements are derived from the model's state.
- **GameController** acts as an intermediary, processing player inputs (keyboard and mouse) and updating both the model and view as necessary. It also handles event-driven tasks, such as triggering interactions or crafting events.

### 2.2 Grid and Entity Placement

- A **Grid** class was implemented to provide a structured system for placing and managing in-game entities. This ensures that all entities have a specific position and can interact within a defined boundary.
- The grid supports dynamic placement and retrieval of entities using a `List<Entity>` structure, allowing flexible management of various entity types.
- An abstract class **Entity** was introduced to standardize the behavior of all in-game objects. Key features include:
  - Abstract method `render()` to enforce consistent rendering for all derived entities.
  - Centralized logic for position and interactions within the grid.
- This approach enables seamless addition of new entities, as they only need to inherit from **Entity** and implement its required methods.

### 2.3 Player and Directional Movement

- The **Player** class, inheriting from **Entity**, represents the controllable character in the game.
- To facilitate directional logic and neighbor interactions, an `enum Direction` was introduced. This simplifies determining relative positions, such as the entity in front of the player.
- The `direction` attribute in the Player class enables precise control of the player's orientation and facing behavior.
- **KeyHandler**, an inner class of **GameController**, was implemented to map keyboard inputs (e.g., arrow keys) to player movement. It utilizes the `KeyListener` interface and provides a streamlined method to handle key presses and releases.

### 2.4 Resource System

- The **Resource** class serves as the foundation for in-game resources. Two specialized subclasses were developed:
  - **LaboriousResource**: Represents resources requiring longer collection times. Players are temporarily immobilized during the collection process.
  - **TimedResource**: Represents resources with limited collection windows, adding a layer of urgency to gameplay.
- Interaction logic for these resources was handled through `handleInteraction()` methods in **GameController**, which differentiate between the collection mechanisms.
- To enhance modularity and reusability, methods like `renderResource()` and `renderBar()` were implemented to simplify resource visualization, including progress bars for timed interactions.
- For LaboriousResource, a `isBlocked` attribute was added to the Player class, preventing movement during the collection process. Getter and setter methods were implemented to manage this state.

### 2.5 Inventory System

- An **Inventory** class was implemented to manage collected resources using a `Map<String, Integer>`. This approach allows flexible tracking of resource quantities and types.
- Each **Resource** instance includes an `inventoryName` attribute for easy identification within the inventory.
- The Player class was extended with a **final Inventory** instance, ensuring seamless integration with other gameplay mechanics like crafting and trading.
- An **InventoryView** (extending `JFrame`) was developed to visually display the inventory. It features:
  - A list of resources and their quantities.
  - Dynamic updates based on inventory changes.
  - A user-friendly interface triggered by the "I" key.
- Additional functionality includes methods for adding, removing, and updating resources, enabling dynamic gameplay scenarios such as crafting and resource trading.

### 2.6 Crafting System

- Crafting recipes were implemented through the **Recipe** class, with two specialized subclasses:
  - **InstantaneousRecipe**: Represents recipes that are crafted immediately upon application.
  - **TemporizedRecipe**: Represents recipes requiring a time delay, adding strategic depth to the crafting process.
- A **RecipeManager** was developed to store and manage crafting recipes. Recipes are stored in a centralized static list for easy access and scalability.
- The **Inventory** class was extended with an `applyRecipe(Recipe recipe)` method to enable crafting. This method verifies resource availability, deducts required materials, and adds the crafted item to the inventory.
- The **InventoryView** was updated to support crafting interactions, providing a seamless user experience for selecting and applying recipes.

### 2.7 Market System

- A **Market** class, inheriting from **Entity**, was developed to facilitate trading of resources and machines.
- Prices for resources and machines are managed through two maps:
  - `Map<String, Integer> resourcePrices`
  - `Map<String, Integer> machinePrices`
- Prices are initialized dynamically in the `initializePrices()` method, allowing for future expansion and market dynamics.
- A **MarketView** was created to enable player interactions with the market. This interface allows players to:
  - Buy resources or machines using in-game currency.
  - Sell excess resources for profit.
- The **Inventory** class includes a `money` attribute to track the player’s in-game currency, enabling seamless integration with the market system.

### 2.8 Machine System

- **Machine**, **HarvestMachine**, and **FactoryMachine** classes were implemented to add depth to resource management and crafting.
- Shared functionality was encapsulated in the base Machine class, while specific behaviors were defined in the subclasses.
- A **MachineAttributes** class was introduced to manage machine-specific properties, such as:
  - Speed: Determines the rate of resource collection or crafting.
  - Capacity: Limits the amount of resources a machine can hold.
  - Fragility: Adds a chance for machine breakdowns, increasing strategic complexity.
- **HarvestMachine**:
  - Targets specific resources for automated collection.
  - Includes a `targetResourcePosition` attribute to identify the resource it is harvesting.
  - Implements custom logic in the `performAction()` method, which is periodically triggered by a `Timer` in GameController.
- **FactoryMachine**:
  - Processes recipes to produce new items.
  - Includes a `selectedRecipe` attribute, allowing players to assign specific recipes to the machine.
  - Integrates seamlessly with the crafting system, enabling automated production.
- Interaction views, such as **HarvestMachineView**, provide players with detailed control and status monitoring of their machines.

### 2.9 Game Saving and Loading

- A custom **Serializable** interface was implemented to enable human-readable game state saving and loading, ensuring compatibility with text-based editors.
- Key components like Grid, Entity, Inventory, and Recipe were extended with `serialize()` methods to convert their state into storable formats.
- **GameModel** includes a `saveGame()` method that writes serialized data to a file. This method ensures that all relevant game data, including player state and grid entities, is preserved.
- A `loadGame()` static method reconstructs the game state from saved data. Helper methods, such as `ParseInventory` and `CreateResource`, manage complexity during the deserialization process.
- To simplify recipe recreation, a unique index was assigned to each Recipe instance, stored in the RecipeManager. This allows recipes to be easily restored using their corresponding indices.

### 2.10 Additional Features

- **Settings Panel**: A **GlobalSettings** class was implemented to store configurable game settings. The **SettingsPanel** provides a user-friendly interface for modifying these settings, accessible from the Welcome Screen.
- **MouseHandler**: BFS-based pathfinding was added to GameController, enabling players to navigate the grid by clicking on a target location. Additional mouse functionalities include opening the inventory and placing machines.
- **MainPanel**: Combines the game grid with a sidebar for displaying resource and machine visuals, enhancing the UI.
- **Welcome Screen**: Features options to start a new game, continue from a saved game, or exit. The "Continue Saved Game" button required integrating the save/load system for seamless transitions.

## 3. Class Design Diagram

![](D:\upcite\POO\space-harvester\ClassDesignDiagram.png)

## 4. Known Issues and Limitations

1. **Grid Size Hardcoding**: Grid dimensions were hardcoded, making global adjustments challenging and prone to errors.
2. **Machine Action Logic**: The `performAction` method could be further optimized to better simulate realistic player interactions with resources and crafting.
3. **Aesthetics**: Visual designs for entities and views are basic, limiting the overall presentation quality. Improvements in art assets and UI design would significantly enhance the game’s appeal.
4. **Code Duplication**: Some methods in GameController, such as handling interactions and placing machines, contain repetitive logic that could be refactored for better modularity.

## 5. Potential Extensions

1. **Sound Effects**: Adding audio feedback for player actions, resource interactions, and machine operations would enhance immersion.
2. **Dynamic Recipe Unlocking**: Introduce recipe unlocking mechanisms tied to player progress, specific machines, or milestones.
3. **Warehouse System**: Implement automated resource storage and retrieval using drones or conveyors, enhancing gameplay depth and fitting the Space Harvester theme.
4. **New Worlds**: Add wormhole mechanics to transport players to new worlds with unique challenges, resources, and machines. Each world could feature distinct gameplay mechanics, further enriching the game.
5. **Multiplayer Mode**: Explore the possibility of a multiplayer version, allowing cooperative gameplay or competitive trading systems.
6. **Improved Art and Animations**: Enhance the visual appeal of the game by incorporating better-designed sprites, animations, and UI elements.

## 6. Conclusion

This project successfully implemented a foundational game using the MVC pattern, incorporating features like player movement, resource collection, crafting, trading, and saving/loading. Despite some limitations, the design provides a robust framework for future expansion and improvements. The modular nature of the codebase allows for seamless integration of new features, ensuring long-term viability and scalability.

The detailed design decisions, such as abstracting entities and modularizing crafting and resource systems, ensure the game is adaptable to future requirements. The project represents a strong foundation for iterative development and highlights the potential for further creativity and innovation.