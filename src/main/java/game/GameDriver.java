/************************************************************
 * File:       GameDriver.java
 * Author(s):  CJ Remillard (cjRem44x on Github)
 *
 * Description: Orchestrates game initialization and startup.
 *              Creates and connects all game components.
 ************************************************************/
package main.java.game;

import main.java.game.config.GameConfig;
import main.java.game.engine.GameEngine;
import main.java.game.entities.Player;
import main.java.game.input.KeyboardInput;
import main.java.game.renderer.GameWindow;
import main.java.game.renderer.RenderEngine;

public class GameDriver
{
    private GameEngine engine;
    private Player player;
    private KeyboardInput inputHandler;
    private RenderEngine renderEngine;
    private GameWindow gameWindow;

    public GameDriver()
    {
        // Initialize components
        initializeComponents();

        // Connect components
        connectComponents();

        // Start game
        engine.start();
        engine.loop();
    }

    private void initializeComponents()
    {
        // Create player
        player = new Player(
            GameConfig.PLAYER_START_X,
            GameConfig.PLAYER_START_Y,
            GameConfig.PLAYER_WIDTH,
            GameConfig.PLAYER_HEIGHT,
            GameConfig.PLAYER_SPEED
        );

        // Create input handler
        inputHandler = new KeyboardInput(player);

        // Create render engine
        renderEngine = new RenderEngine();

        // Create game window
        gameWindow = new GameWindow(renderEngine);
        gameWindow.addKeyListener(inputHandler);

        // Create game engine
        engine = new GameEngine();
    }

    private void connectComponents()
    {
        // Initialize engine with all components
        engine.initialize(player, inputHandler, renderEngine, gameWindow);
    }
}

