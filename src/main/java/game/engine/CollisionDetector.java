/************************************************************
 * File:       CollisionDetector.java
 * Author(s):  CJ Remillard (cjRem44x on Github)
 *
 * Description: Handles collision detection between game objects.
 ************************************************************/
package main.java.game.engine;

import main.java.game.entities.GameObject;
import main.java.game.entities.Ball;
import main.java.game.entities.Player;
import main.java.game.entities.Brick;

public class CollisionDetector
{
    public static boolean checkCollision(GameObject obj1, GameObject obj2)
    {
        return obj1.getX() < obj2.getX() + obj2.getWidth() &&
               obj1.getX() + obj1.getWidth() > obj2.getX() &&
               obj1.getY() < obj2.getY() + obj2.getHeight() &&
               obj1.getY() + obj1.getHeight() > obj2.getY();
    }

    public static void handleBallPlayerCollision(Ball ball, Player player)
    {
        if (checkCollision(ball, player))
        {
            // Calculate where ball hit paddle (for angle variation)
            int paddleCenter = player.getX() + player.getWidth() / 2;
            int ballCenter = ball.getX() + ball.getWidth() / 2;
            int hitOffset = ballCenter - paddleCenter;

            // Bounce ball upward
            ball.bounceVertical();

            // Adjust horizontal velocity based on where it hit
            int newVelocityX = hitOffset / 10;
            if (newVelocityX == 0) newVelocityX = ball.getVelocityX() > 0 ? 1 : -1;

            // Keep vertical velocity magnitude but ensure upward
            int velocityY = -Math.abs(ball.getVelocityY());
            ball.setVelocity(newVelocityX * 4, velocityY);

            // Move ball above paddle to prevent multiple collisions
            ball.setY(player.getY() - ball.getHeight());
        }
    }

    public static boolean handleBallBrickCollision(Ball ball, Brick brick)
    {
        if (brick.isDestroyed()) return false;

        if (checkCollision(ball, brick))
        {
            // Determine collision side
            int ballCenterX = ball.getX() + ball.getWidth() / 2;
            int ballCenterY = ball.getY() + ball.getHeight() / 2;
            int brickCenterX = brick.getX() + brick.getWidth() / 2;
            int brickCenterY = brick.getY() + brick.getHeight() / 2;

            int deltaX = ballCenterX - brickCenterX;
            int deltaY = ballCenterY - brickCenterY;

            // Determine if collision is more horizontal or vertical
            if (Math.abs(deltaX) > Math.abs(deltaY))
            {
                ball.bounceHorizontal();
            }
            else
            {
                ball.bounceVertical();
            }

            brick.destroy();
            return true;
        }

        return false;
    }
}
