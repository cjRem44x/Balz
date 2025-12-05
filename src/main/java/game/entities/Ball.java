/************************************************************
 * File:       Ball.java
 * Author(s):  CJ Remillard (cjRem44x on Github)
 *
 * Description: Ball entity with physics for bouncing.
 ************************************************************/
package main.java.game.entities;

import main.java.game.config.GameConfig;

public class Ball extends GameObject
{
    private int velocityX;
    private int velocityY;
    private boolean active;

    public Ball(int x, int y, int size)
    {
        super(x, y, size, size);
        this.velocityX = GameConfig.BALL_SPEED;
        this.velocityY = -GameConfig.BALL_SPEED;
        this.active = true;
    }

    @Override
    public void update()
    {
        if (!active) return;

        // Update position
        x += velocityX;
        y += velocityY;

        // Bounce off walls
        if (x <= 0 || x >= GameConfig.WINDOW_WIDTH - width)
        {
            velocityX = -velocityX;
            x = Math.max(0, Math.min(x, GameConfig.WINDOW_WIDTH - width));
        }

        // Bounce off top
        if (y <= 0)
        {
            velocityY = -velocityY;
            y = 0;
        }

        // Check if ball fell off bottom (lose condition)
        if (y >= GameConfig.WINDOW_HEIGHT)
        {
            active = false;
        }
    }

    public void bounceVertical()
    {
        velocityY = -velocityY;
    }

    public void bounceHorizontal()
    {
        velocityX = -velocityX;
    }

    public void reset()
    {
        x = GameConfig.BALL_START_X;
        y = GameConfig.BALL_START_Y;
        velocityX = GameConfig.BALL_SPEED;
        velocityY = -GameConfig.BALL_SPEED;
        active = true;
    }

    // Getters
    public boolean isActive() { return active; }
    public int getVelocityX() { return velocityX; }
    public int getVelocityY() { return velocityY; }

    // Setters
    public void setActive(boolean active) { this.active = active; }
    public void setVelocity(int vx, int vy)
    {
        this.velocityX = vx;
        this.velocityY = vy;
    }
}
