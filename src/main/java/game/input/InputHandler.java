/************************************************************
 * File:       InputHandler.java
 * Author(s):  CJ Remillard (cjRem44x on Github)
 *
 * Description: Interface for input handling. Allows for
 *              different input implementations (keyboard,
 *              mouse, gamepad, etc.).
 ************************************************************/
package main.java.game.input;

public interface InputHandler
{
    void handleInput();
    void cleanup();
}
