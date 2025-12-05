/************************************************************
 * File:       RenderEngine.java
 * Author(s):  CJ Remillard (cjRem44x on Github)
 *
 * Description: Handles all rendering operations. Draws game
 *              objects, bricks, balls, and UI to the screen.
 ************************************************************/
package main.java.game.renderer;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import main.java.game.entities.*;
import main.java.game.config.GameConfig;
import main.java.game.engine.GameState;

public class RenderEngine
{
    private Player player;
    private Ball ball;
    private List<Brick> bricks;
    private int score;
    private int lives;
    private GameState gameState;

    private Color playerColor;
    private Color ballColor;
    private Color textColor;

    public RenderEngine()
    {
        this.bricks = new ArrayList<>();
        this.score = 0;
        this.lives = 3;
        this.gameState = GameState.PLAYING;

        this.playerColor = new Color(
            GameConfig.PLAYER_COLOR[0],
            GameConfig.PLAYER_COLOR[1],
            GameConfig.PLAYER_COLOR[2]
        );
        this.ballColor = new Color(
            GameConfig.BALL_COLOR[0],
            GameConfig.BALL_COLOR[1],
            GameConfig.BALL_COLOR[2]
        );
        this.textColor = new Color(
            GameConfig.TEXT_COLOR[0],
            GameConfig.TEXT_COLOR[1],
            GameConfig.TEXT_COLOR[2]
        );
    }

    public void setPlayer(Player player)
    {
        this.player = player;
    }

    public void setBall(Ball ball)
    {
        this.ball = ball;
    }

    public void addBrick(Brick brick)
    {
        bricks.add(brick);
    }

    public void clearBricks()
    {
        bricks.clear();
    }

    public void setScore(int score)
    {
        this.score = score;
    }

    public void setLives(int lives)
    {
        this.lives = lives;
    }

    public void setGameState(GameState state)
    {
        this.gameState = state;
    }

    public void render(Graphics g)
    {
        // Enable anti-aliasing for smoother graphics
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Render bricks with enhanced neon glow and lighting
        for (Brick brick : bricks)
        {
            if (!brick.isDestroyed())
            {
                Graphics2D g2 = (Graphics2D) g;
                Color brickColor = brick.getColor();

                // Outer glow (largest, most transparent)
                Color outerGlow = new Color(brickColor.getRed(), brickColor.getGreen(),
                                           brickColor.getBlue(), 40);
                g2.setColor(outerGlow);
                g2.fillRect(brick.getX() - 3, brick.getY() - 3,
                           brick.getWidth() + 6, brick.getHeight() + 6);

                // Mid glow
                Color midGlow = new Color(brickColor.getRed(), brickColor.getGreen(),
                                         brickColor.getBlue(), 80);
                g2.setColor(midGlow);
                g2.fillRect(brick.getX() - 1, brick.getY() - 1,
                           brick.getWidth() + 2, brick.getHeight() + 2);

                // Main brick body
                g.setColor(brickColor);
                g.fillRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());

                // Inner highlight (top-left lighting effect)
                Color highlight = new Color(
                    Math.min(255, brickColor.getRed() + 60),
                    Math.min(255, brickColor.getGreen() + 60),
                    Math.min(255, brickColor.getBlue() + 60)
                );
                g2.setColor(highlight);
                g2.fillRect(brick.getX() + 2, brick.getY() + 2, brick.getWidth() - 4, 3);

                // Bright outline
                g2.setColor(brickColor.brighter().brighter());
                g2.setStroke(new java.awt.BasicStroke(2));
                g2.drawRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
                g2.setStroke(new java.awt.BasicStroke(1));
            }
        }

        // Render player with enhanced neon glow and lighting
        if (player != null)
        {
            Graphics2D g2 = (Graphics2D) g;

            // Outer glow layer
            g2.setColor(new Color(playerColor.getRed(), playerColor.getGreen(),
                                 playerColor.getBlue(), 60));
            g2.fillRect(player.getX() - 4, player.getY() - 4,
                       player.getWidth() + 8, player.getHeight() + 8);

            // Mid glow layer
            g2.setColor(new Color(playerColor.getRed(), playerColor.getGreen(),
                                 playerColor.getBlue(), 120));
            g2.fillRect(player.getX() - 2, player.getY() - 2,
                       player.getWidth() + 4, player.getHeight() + 4);

            // Main paddle
            g.setColor(playerColor);
            g.fillRect(player.getX(), player.getY(), player.getWidth(), player.getHeight());

            // Top highlight for lighting effect
            g2.setColor(Color.WHITE);
            g2.fillRect(player.getX() + 2, player.getY() + 2, player.getWidth() - 4, 3);

            // Bright border
            g2.setColor(playerColor.brighter().brighter());
            g2.setStroke(new java.awt.BasicStroke(3));
            g2.drawRect(player.getX(), player.getY(), player.getWidth(), player.getHeight());
            g2.setStroke(new java.awt.BasicStroke(1));
        }

        // Render ball with intense multi-layer glow
        if (ball != null && ball.isActive())
        {
            Graphics2D g2 = (Graphics2D) g;

            // Outermost glow (large halo)
            g2.setColor(new Color(255, 255, 255, 40));
            g2.fillOval(ball.getX() - 6, ball.getY() - 6, ball.getWidth() + 12, ball.getHeight() + 12);

            // Outer glow
            g2.setColor(new Color(255, 255, 255, 80));
            g2.fillOval(ball.getX() - 4, ball.getY() - 4, ball.getWidth() + 8, ball.getHeight() + 8);

            // Mid glow
            g2.setColor(new Color(255, 255, 255, 160));
            g2.fillOval(ball.getX() - 2, ball.getY() - 2, ball.getWidth() + 4, ball.getHeight() + 4);

            // Inner glow
            g2.setColor(new Color(255, 255, 255, 220));
            g2.fillOval(ball.getX() - 1, ball.getY() - 1, ball.getWidth() + 2, ball.getHeight() + 2);

            // Main ball - super bright core
            g.setColor(ballColor);
            g.fillOval(ball.getX(), ball.getY(), ball.getWidth(), ball.getHeight());
        }

        // Render UI
        renderUI(g);

        // Render game state messages
        if (gameState == GameState.GAME_OVER)
        {
            renderGameOver(g);
        }
        else if (gameState == GameState.WIN)
        {
            renderWin(g);
        }
    }

    private void renderUI(Graphics g)
    {
        g.setColor(textColor);
        g.setFont(new Font("Monospaced", Font.BOLD, 20));
        g.drawString("SCORE: " + score, 10, 30);
        g.drawString("LIVES: " + lives, GameConfig.WINDOW_WIDTH - 140, 30);
    }

    private void renderGameOver(Graphics g)
    {
        g.setColor(new Color(0, 0, 0, 200));
        g.fillRect(0, 0, GameConfig.WINDOW_WIDTH, GameConfig.WINDOW_HEIGHT);

        // Neon Pink "GAME OVER"
        g.setColor(new Color(255, 20, 147));
        g.setFont(new Font("Monospaced", Font.BOLD, 60));
        String text = "GAME OVER";
        int textWidth = g.getFontMetrics().stringWidth(text);
        g.drawString(text, (GameConfig.WINDOW_WIDTH - textWidth) / 2, GameConfig.WINDOW_HEIGHT / 2 - 30);

        // Neon Green Score
        g.setColor(new Color(0, 255, 127));
        g.setFont(new Font("Monospaced", Font.BOLD, 24));
        String scoreText = "FINAL SCORE: " + score;
        textWidth = g.getFontMetrics().stringWidth(scoreText);
        g.drawString(scoreText, (GameConfig.WINDOW_WIDTH - textWidth) / 2, GameConfig.WINDOW_HEIGHT / 2 + 20);

        // Neon Cyan instruction
        g.setColor(new Color(0, 255, 255));
        g.setFont(new Font("Monospaced", Font.PLAIN, 18));
        String restartText = "[PRESS SPACE TO RESTART]";
        textWidth = g.getFontMetrics().stringWidth(restartText);
        g.drawString(restartText, (GameConfig.WINDOW_WIDTH - textWidth) / 2, GameConfig.WINDOW_HEIGHT / 2 + 60);
    }

    private void renderWin(Graphics g)
    {
        g.setColor(new Color(0, 0, 0, 200));
        g.fillRect(0, 0, GameConfig.WINDOW_WIDTH, GameConfig.WINDOW_HEIGHT);

        // Neon Yellow "YOU WIN!"
        g.setColor(new Color(255, 255, 0));
        g.setFont(new Font("Monospaced", Font.BOLD, 60));
        String text = "YOU WIN!";
        int textWidth = g.getFontMetrics().stringWidth(text);
        g.drawString(text, (GameConfig.WINDOW_WIDTH - textWidth) / 2, GameConfig.WINDOW_HEIGHT / 2 - 30);

        // Neon Lime Green Score
        g.setColor(new Color(57, 255, 20));
        g.setFont(new Font("Monospaced", Font.BOLD, 24));
        String scoreText = "FINAL SCORE: " + score;
        textWidth = g.getFontMetrics().stringWidth(scoreText);
        g.drawString(scoreText, (GameConfig.WINDOW_WIDTH - textWidth) / 2, GameConfig.WINDOW_HEIGHT / 2 + 20);

        // Neon Magenta instruction
        g.setColor(new Color(255, 0, 255));
        g.setFont(new Font("Monospaced", Font.PLAIN, 18));
        String restartText = "[PRESS SPACE TO RESTART]";
        textWidth = g.getFontMetrics().stringWidth(restartText);
        g.drawString(restartText, (GameConfig.WINDOW_WIDTH - textWidth) / 2, GameConfig.WINDOW_HEIGHT / 2 + 60);
    }
}

