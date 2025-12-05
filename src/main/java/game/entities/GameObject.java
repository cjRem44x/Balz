/************************************************************
 * File:       GameObject.java
 * Author(s):  CJ Remillard (cjRem44x on Github)
 *
 * Description: Base class for all game objects. Provides
 *              common properties like position and dimensions.
 ************************************************************/
package main.java.game.entities;

public abstract class GameObject
{
    protected int x;
    protected int y;
    protected int width;
    protected int height;

    public GameObject(int x, int y, int width, int height)
    {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    // Getters
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }

    // Setters
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }
    public void setPosition(int x, int y)
    {
        this.x = x;
        this.y = y;
    }

    // Abstract methods to be implemented by subclasses
    public abstract void update();
}
