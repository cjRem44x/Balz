/************************************************************
 * File:       Player.java
 * Author(s):  CJ Remillard (cjRem44x on Github)
 *
 * Description: Player entity representing the controllable bar/
 *              paddle. Handles movement and boundary checking.
 ************************************************************/
package main.java.game.entities;

import main.java.game.config.GameConfig;

public class Player extends GameObject
{
    private int speed;
    private int moveDirection; // -1 = left, 0 = stopped, 1 = right

    public Player(int x, int y, int width, int height, int speed)
    {
        super(x, y, width, height);
        this.speed = speed;
        this.moveDirection = 0;
    }

    @Override
    public void update()
    {
        // Update position based on movement direction
        x += moveDirection * speed;

        // Boundary checking
        if (x < 0)
        {
            x = 0;
        }
        if (x > GameConfig.WINDOW_WIDTH - width)
        {
            x = GameConfig.WINDOW_WIDTH - width;
        }
    }

    // Movement control
    public void moveLeft()
    {
        moveDirection = -1;
    }

    public void moveRight()
    {
        moveDirection = 1;
    }

    public void stopMoving()
    {
        moveDirection = 0;
    }

    // Getters
    public int getSpeed() { return speed; }

    // Setters
    public void setSpeed(int speed) { this.speed = speed; }
}
