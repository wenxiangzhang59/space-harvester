# 🚀 Space Harvester 🌌

**Space Harvester** is a grid-based resource management game with a space exploration theme. Players navigate a grid to collect resources, craft items, and utilize machines, all while managing their inventory and planning optimal strategies.

## 🌟 Features

### 🪙 Resource Collection

- **⏳ Laborious Resources**: Require time to collect (e.g., 2 seconds), during which the player cannot move.
- **⚡ Timed Resources**: Available instantly but require cooldown before becoming available again.

### 🎮 Player Interaction

- **🕹️ Player Movement**: Navigate the grid using arrow keys.
- **🔍 Grid Exploration**: Interact with nearby tiles to collect resources or operate machines.
- **📦 Inventory Management**: Access and manage resources, machines, and crafting recipes through an inventory system.

### 🤖 Machines

- **🛠️ Harvest Machines**: Automatically collect resources from nearby tiles, with types including fragile machines that require repairs.
- **🏭 Factory Machines**: Process resources into more advanced items using recipes, allowing complex crafting systems.

### 🛒 Markets

- **💱 Trading**: Interact with market entities to buy or sell resources and machines, expanding gameplay possibilities.

## 🖥️ How to Run

1. Clone or download the project files.
2. Compile the Java files:
   ```
   javac -d build -sourcepath src/main/java src/main/java/SpaceHarvester.java
   ```
3. Run the game:
   ```
   java -cp build SpaceHarvester
   ```

## 🎮 Controls

- **⬆️⬇️⬅️➡️ Arrow Keys**: Move the player across the grid.
- **⏺️ Space Bar**: Interact with the tile in the current direction.
- **📁 I**: Open the inventory view.
- **🏗️ P**: Place a machine on the grid.
- **🖱️ Left Mouse Button**: Automatically pathfind and move to the clicked position.
- **🖱️ Right Mouse Button**: Open the context menu to place a machine or open the inventory.

## 🕹️ Gameplay Mechanics

1. **🗺️ Grid Navigation**:

   - The grid is dynamically populated with resources, machines, and market entities.
   - Each tile has specific interactions based on the entity present.

2. **🪙 Resource Collection**:

   - Time-based and cooldown-based mechanics ensure strategic planning for resource gathering.

3. **🤖 Machine Operation**:

   - Machines automate resource collection or processing, with some requiring manual repairs.
   - Place machines strategically to optimize output.

4. **🛒 Market Trading**:
   - Expand gameplay by trading resources and upgrading inventory via the market system.

## 🛠️ Architecture

- **🏛️ MVC Design Pattern**:

  - **Model**: Manages game state, including the grid, player, and entities.
  - **View**: Renders the grid and UI components such as inventory and market.
  - **Controller**: Handles player input and interaction logic.

- **💾 File Saving and Loading**:
  - Supports saving the current game state to a file and loading it later.
  - Ensures continuity by preserving grid entities, player inventory, and machine states.

## 🔮 Future Enhancements

1. **🌐 Multiplayer Mode**:
   - Enable cooperative or competitive gameplay with multiple players.
2. **🛠️ Advanced Crafting System**:
   - Introduce multi-step crafting recipes and new resource types.
3. **🌟 Dynamic Events**:
   - Add random events like meteor showers or resource respawns to enhance replayability.

## 👩‍💻 Credits

Developed by Wenxiang Zhang as a demonstration of a grid-based resource management game using Java Swing and the MVC architecture.

**Special Thanks**:

- To my sister for her incredible contributions to the game's artwork, including stunning sbackgrounds and character designs! 🎨❤️
