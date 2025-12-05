/************************************************************
 * File:       GameEngine.java
 * Author(s):  CJ Remillard (cjRem44x on Github)
 *
 * Description: Core game engine managing the main game loop,
 *              timing, and coordinating game components.
 *              Uses Swing Timer for proper EDT integration.
 ************************************************************/
package main.java.game.engine;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.Timer;
import main.java.game.config.GameConfig;
import main.java.game.entities.*;
import main.java.game.input.KeyboardInput;
import main.java.game.renderer.GameWindow;
import main.java.game.renderer.RenderEngine;

public class GameEngine
{
    private boolean isGameRunning;
    private RenderEngine renderEngine;
    private GameWindow gameWindow;
    private KeyboardInput inputHandler;
    private Player player;
    private Ball ball;
    private List<Brick> bricks;
    private Timer gameTimer;

    // Game state
    private GameState gameState;
    private int score;
    private int lives;

    // FPS tracking
    private int frameCount;
    private long fpsTimer;

    public GameEngine()
    {
        isGameRunning = false;
        frameCount = 0;
        fpsTimer = System.currentTimeMillis();
        bricks = new ArrayList<>();
        score = 0;
        lives = 3;
        gameState = GameState.PLAYING;
    }

    public void initialize(Player player, KeyboardInput inputHandler,
                          RenderEngine renderEngine, GameWindow gameWindow)
    {
        this.player = player;
        this.inputHandler = inputHandler;
        this.renderEngine = renderEngine;
        this.gameWindow = gameWindow;

        // Create ball
        ball = new Ball(
            GameConfig.BALL_START_X,
            GameConfig.BALL_START_Y,
            GameConfig.BALL_SIZE
        );

        // Setup render engine
        renderEngine.setPlayer(player);
        renderEngine.setBall(ball);

        // Create brick layout
        createBricks();
    }

    private void createBricks()
    {
        renderEngine.clearBricks();
        bricks.clear();

        for (int row = 0; row < GameConfig.BRICK_ROWS; row++)
        {
            for (int col = 0; col < GameConfig.BRICK_COLS; col++)
            {
                int x = GameConfig.BRICK_OFFSET_LEFT + col * (GameConfig.BRICK_WIDTH + GameConfig.BRICK_PADDING);
                int y = GameConfig.BRICK_OFFSET_TOP + row * (GameConfig.BRICK_HEIGHT + GameConfig.BRICK_PADDING);

                int[] colorArray = GameConfig.BRICK_COLORS[row % GameConfig.BRICK_COLORS.length];
                Color color = new Color(colorArray[0], colorArray[1], colorArray[2]);

                Brick brick = new Brick(x, y, GameConfig.BRICK_WIDTH, GameConfig.BRICK_HEIGHT,
                                       color, GameConfig.POINTS_PER_BRICK);
                bricks.add(brick);
                renderEngine.addBrick(brick);
            }
        }
    }

    public void start()
    {
        isGameRunning = true;
    }

    public void stop()
    {
        isGameRunning = false;
        if (gameTimer != null)
        {
            gameTimer.stop();
        }
    }

    public void loop()
    {
        // Create Swing Timer for game loop (runs on EDT)
        gameTimer = new Timer((int)GameConfig.FRAME_TIME_MS, new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                if (isGameRunning)
                {
                    // Check for restart
                    if ((gameState == GameState.GAME_OVER || gameState == GameState.WIN)
                        && inputHandler.isSpacePressed())
                    {
                        inputHandler.consumeSpace();
                        resetGame();
                    }

                    // Process input
                    inputHandler.handleInput();

                    // Update game state
                    if (gameState == GameState.PLAYING)
                    {
                        update();
                    }

                    // Render
                    render();

                    // FPS tracking (optional)
                    frameCount++;
                    long currentTime = System.currentTimeMillis();
                    if (currentTime - fpsTimer >= 1000)
                    {
                        // Uncomment to see FPS in console
                        // System.out.println("[ENGINE] FPS: " + frameCount);
                        frameCount = 0;
                        fpsTimer = currentTime;
                    }
                }
            }
        });

        gameTimer.start();
    }

    private void update()
    {
        // Update player
        player.update();

        // Update ball
        ball.update();

        // Check ball-player collision
        CollisionDetector.handleBallPlayerCollision(ball, player);

        // Check ball-brick collisions
        for (Brick brick : bricks)
        {
            if (CollisionDetector.handleBallBrickCollision(ball, brick))
            {
                score += brick.getPoints();
            }
        }

        // Check win condition
        boolean allBricksDestroyed = true;
        for (Brick brick : bricks)
        {
            if (!brick.isDestroyed())
            {
                allBricksDestroyed = false;
                break;
            }
        }

        if (allBricksDestroyed)
        {
            gameState = GameState.WIN;
            renderEngine.setGameState(gameState);
        }

        // Check if ball fell off screen
        if (!ball.isActive())
        {
            lives--;
            if (lives <= 0)
            {
                gameState = GameState.GAME_OVER;
                renderEngine.setGameState(gameState);
            }
            else
            {
                // Reset ball
                ball.reset();
            }
        }

        // Update render engine
        renderEngine.setScore(score);
        renderEngine.setLives(lives);
    }

    private void render()
    {
        // Refresh window (triggers paintComponent)
        gameWindow.refresh();
    }

    private void resetGame()
    {
        // Reset game state
        score = 0;
        lives = 3;
        gameState = GameState.PLAYING;

        // Reset player
        player.setPosition(GameConfig.PLAYER_START_X, GameConfig.PLAYER_START_Y);

        // Reset ball
        ball.reset();

        // Recreate bricks
        createBricks();

        // Update render engine
        renderEngine.setScore(score);
        renderEngine.setLives(lives);
        renderEngine.setGameState(gameState);
    }

    public boolean isRunning()
    {
        return isGameRunning;
    }
}

