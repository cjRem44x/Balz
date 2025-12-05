/************************************************************
 * File:       Brick.java
 * Author(s):  CJ Remillard (cjRem44x on Github)
 *
 * Description: Brick entity that can be destroyed by the ball.
 ************************************************************/
package main.java.game.entities;

import java.awt.Color;

public class Brick extends GameObject
{
    private boolean destroyed;
    private Color color;
    private int points;

    public Brick(int x, int y, int width, int height, Color color, int points)
    {
        super(x, y, width, height);
        this.destroyed = false;
        this.color = color;
        this.points = points;
    }

    @Override
    public void update()
    {
        // Bricks don't move
    }

    public void destroy()
    {
        destroyed = true;
    }

    // Getters
    public boolean isDestroyed() { return destroyed; }
    public Color getColor() { return color; }
    public int getPoints() { return points; }

    // Setters
    public void setDestroyed(boolean destroyed) { this.destroyed = destroyed; }
}
