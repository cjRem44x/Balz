/************************************************************
 * File:       KeyboardInput.java
 * Author(s):  CJ Remillard (cjRem44x on Github)
 *
 * Description: Handles keyboard input for player control.
 *              Implements KeyListener to capture key events.
 ************************************************************/
package main.java.game.input;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import main.java.game.entities.Player;

public class KeyboardInput implements KeyListener, InputHandler
{
    private Player player;
    private boolean leftPressed = false;
    private boolean rightPressed = false;
    private boolean spacePressed = false;

    public KeyboardInput(Player player)
    {
        this.player = player;
    }

    @Override
    public void handleInput()
    {
        // Update player movement based on key states
        if (leftPressed && !rightPressed)
        {
            player.moveLeft();
        }
        else if (rightPressed && !leftPressed)
        {
            player.moveRight();
        }
        else
        {
            player.stopMoving();
        }
    }

    @Override
    public void keyPressed(KeyEvent e)
    {
        int code = e.getKeyCode();

        switch (code)
        {
            case KeyEvent.VK_A:
            case KeyEvent.VK_LEFT:
                leftPressed = true;
                break;
            case KeyEvent.VK_D:
            case KeyEvent.VK_RIGHT:
                rightPressed = true;
                break;
            case KeyEvent.VK_SPACE:
                spacePressed = true;
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e)
    {
        int code = e.getKeyCode();

        switch (code)
        {
            case KeyEvent.VK_A:
            case KeyEvent.VK_LEFT:
                leftPressed = false;
                break;
            case KeyEvent.VK_D:
            case KeyEvent.VK_RIGHT:
                rightPressed = false;
                break;
            case KeyEvent.VK_SPACE:
                spacePressed = false;
                break;
        }
    }

    @Override
    public void keyTyped(KeyEvent e)
    {
        // Not used
    }

    @Override
    public void cleanup()
    {
        leftPressed = false;
        rightPressed = false;
        spacePressed = false;
    }

    // Getter for space key state
    public boolean isSpacePressed()
    {
        return spacePressed;
    }

    public void consumeSpace()
    {
        spacePressed = false;
    }
}
