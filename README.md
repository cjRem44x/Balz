# BALZ - NEON BREAKOUT
A complete Breakout-style arcade game with a stunning **Game Boy Neon aesthetic** built with Java featuring a custom game engine architecture.

## Overview
Balz is a fully-featured 2D Breakout/Arkanoid clone with a retro-futuristic neon visual style. Break all the bricks with the bouncing ball while keeping it from falling off the bottom of the screen. Features smooth physics, collision detection, scoring, lives system, and game state management - all wrapped in vibrant neon colors on a black Game Boy-style screen.

## Game Features
- **🎨 ENHANCED NEON GAME BOY AESTHETIC** - Vibrant neon colors with multi-layer glowing effects
- **80 Glowing Bricks** (8 rows × 10 columns) in expanded neon palette
- **Multi-Layer Glow Effects** on all game objects (outer glow, mid glow, core)
- **Top-Light Highlights** on bricks and paddle for 3D depth effect
- **Intense Ball Glow** with 4-layer halo effect
- **8 Vibrant Neon Colors**: Electric Pink, Purple, Blue Violet, Sky Blue, Cyan, Lime, Gold, Hot Pink
- **Neon Cyan Paddle** with enhanced glow and white highlight strip
- **Physics-based Ball** with realistic bouncing
- **Smart Paddle Control** - ball angle changes based on where it hits
- **Scoring System** - 10 points per brick (800 points max!)
- **Lives System** - 3 lives to clear all bricks
- **Win/Lose Conditions** with restart capability
- **Smooth 120 FPS Gameplay**
- **Monospaced Font UI** for authentic retro feel

## Architecture

### Project Structure
```
src/main/java/
├── Main.java                           # Application entry point
├── game/
│   ├── GameDriver.java                 # Game initialization and component orchestration
│   ├── config/
│   │   └── GameConfig.java             # Central configuration and constants
│   ├── engine/
│   │   ├── GameEngine.java             # Core game loop and game state management
│   │   ├── CollisionDetector.java      # Collision detection system
│   │   └── GameState.java              # Game state enumeration
│   ├── entities/
│   │   ├── GameObject.java             # Base class for all game objects
│   │   ├── Player.java                 # Player paddle entity
│   │   ├── Ball.java                   # Ball with physics
│   │   └── Brick.java                  # Destructible brick entity
│   ├── input/
│   │   ├── InputHandler.java           # Input handling interface
│   │   └── KeyboardInput.java          # Keyboard input implementation
│   └── renderer/
│       ├── RenderEngine.java           # Advanced rendering system with UI
│       └── GameWindow.java             # Game window management
└── archived/                           # Legacy code from v0.x
```

### Design Principles
- **Modular Architecture**: Each component has a single, well-defined responsibility
- **Separation of Concerns**: Game logic, rendering, input, and engine are decoupled
- **Extensibility**: Easy to add new game objects, input methods, or rendering features
- **Clean Code**: Comprehensive documentation headers and consistent naming conventions

## Technical Features
- **Neon Visual Effects** - Glowing outlines and layered glow effects
- **Retro Monospaced Font** - Authentic Game Boy aesthetic
- **Vibrant Color Palette** - 5 distinct neon colors
- Custom game engine with precise frame timing (120 FPS)
- Advanced collision detection (ball-paddle, ball-brick, ball-wall)
- Physics-based ball movement with velocity control
- Smart paddle collision (ball angle varies based on hit position)
- Complete game state management (Playing, Game Over, Win)
- Score and lives tracking
- Restart functionality
- Anti-aliased graphics for smooth visuals
- Professional modular architecture
- Cross-platform build scripts (Windows & Linux/Mac)
- Configurable game constants in centralized config file

### Enhanced Neon Color Palette (8 Colors)
- **Background**: Deep Black (#000000) - Classic GB screen
- **Paddle**: Neon Cyan (#00FFFF) - Multi-layer glow + white highlight
- **Ball**: Pure White (#FFFFFF) - 4-layer intense glow with large halo
- **UI Text**: Neon Spring Green (#00FF7F) - Retro terminal style
- **Bricks** (8 rows with unique colors):
  - Row 1: Electric Pink (#FF0066)
  - Row 2: Electric Purple (#FF66FF)
  - Row 3: Blue Violet (#8A2BE2)
  - Row 4: Deep Sky Blue (#00BFFF)
  - Row 5: Electric Cyan (#00FFFF)
  - Row 6: Electric Lime (#39FF14)
  - Row 7: Electric Gold (#FFD700)
  - Row 8: Hot Pink (#FF69B4)

### Lighting Effects
- **Multi-Layer Glows**: Each object has 3-4 layers of glow (outer, mid, inner, core)
- **Top-Light Highlights**: White/bright highlights on top edges for 3D depth
- **Bright Outlines**: Extra-bright borders using `.brighter().brighter()`
- **Transparency Gradients**: Glow layers use alpha blending (40-220 alpha)

## How to Build and Run

### Two Versions Available

This project includes **two playable versions**:

1. **NEW Version** - Complete Breakout game with bricks, scoring, and lives
2. **ARCHIVED Version (v0.x)** - Original simple paddle demo

### Quick Start (Automated)

**Build BOTH versions:**
```bash
# Linux/Mac
cd scripts
./build-all.sh

# Windows
cd scripts
build-all.bat
```

**Build ONLY the NEW version:**
```bash
# Linux/Mac
cd scripts
./build.sh

# Windows
cd scripts
build.bat
```

### Manual Build
From project root:
```bash
# Create build directory
mkdir -p bin

# Compile NEW version
cd src/main/java
javac -d ../../../bin \
    game/config/*.java \
    game/entities/*.java \
    game/input/*.java \
    game/renderer/*.java \
    game/engine/*.java \
    game/*.java \
    *.java

# Compile ARCHIVED version
javac -d ../../../bin \
    archived/app/v0/*.java \
    archived/*.java

# Run NEW version
cd ../../../bin
java main.java.Main

# OR run ARCHIVED version
java archived.Main
```

### Running After Build

**NEW Version (Complete Breakout):**
```bash
cd bin
java main.java.Main
```

**ARCHIVED Version (v0.x Original):**
```bash
cd bin
java archived.Main

# Or use the convenience script
cd scripts
./run-archived.sh    # Linux/Mac
run-archived.bat     # Windows
```

## Controls
- **A** or **Left Arrow**: Move paddle left
- **D** or **Right Arrow**: Move paddle right
- **SPACE**: Restart game (after Game Over or Win)

## Version History
- **Current Version**: Complete Breakout game with professional architecture
  - Full Breakout gameplay with 50 bricks, ball physics, scoring, and lives
  - Advanced collision detection system
  - Game state management (Playing, Game Over, Win)
  - Professional UI with overlays
  - Fully decoupled component system
  - Comprehensive documentation
  - Enhanced build system
  - Cross-platform support

- **v0.1**: Initial game engine implementation
  - Basic game loop structure
  - GameDriver and GameEngine foundation

- **v0.x (Archived - Still Playable!)**: Original prototype
  - Simple paddle demo with basic movement
  - Monolithic architecture
  - Use `java archived.Main` to play the original version

## How to Play
1. Launch the game
2. Use A/D or Arrow keys to move the paddle
3. Keep the ball from falling off the bottom
4. Break all 50 bricks to win
5. You have 3 lives - don't let the ball fall!
6. Hit the ball with different parts of the paddle to control its angle

## Configuration
Game settings can be modified in `src/main/java/game/config/GameConfig.java`:
- Window dimensions
- Player/Ball/Brick sizes and speeds
- Target FPS
- Brick layout (rows, columns, spacing)
- Colors (background, player, ball, bricks)
- Scoring values

## Author
CJ Remillard (cjRem44x on Github)

## License
See LICENSE file for details
