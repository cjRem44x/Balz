/************************************************************
 * File:       GameConfig.java
 * Author(s):  CJ Remillard (cjRem44x on Github)
 *
 * Description: Central configuration file for game constants
 *              and settings.
 ************************************************************/
package main.java.game.config;

public class GameConfig
{
    // Window Configuration
    public static final int WINDOW_WIDTH = 800;
    public static final int WINDOW_HEIGHT = 600;
    public static final String WINDOW_TITLE = "BALZ - NEON BREAKOUT";

    // Game Loop Configuration
    public static final int TARGET_FPS = 120;
    public static final long FRAME_TIME_MS = 1000 / TARGET_FPS;

    // Player Configuration
    public static final int PLAYER_WIDTH = 100;
    public static final int PLAYER_HEIGHT = 20;
    public static final int PLAYER_SPEED = 10;
    public static final int PLAYER_START_X = (WINDOW_WIDTH / 2) - (PLAYER_WIDTH / 2);
    public static final int PLAYER_START_Y = (int)(WINDOW_HEIGHT * 0.90) - (PLAYER_HEIGHT / 2);

    // Ball Configuration
    public static final int BALL_SIZE = 15;
    public static final int BALL_SPEED = 4;
    public static final int BALL_START_X = (WINDOW_WIDTH / 2) - (BALL_SIZE / 2);
    public static final int BALL_START_Y = PLAYER_START_Y - BALL_SIZE - 10;

    // Brick Configuration
    public static final int BRICK_WIDTH = 75;
    public static final int BRICK_HEIGHT = 20;
    public static final int BRICK_ROWS = 8;
    public static final int BRICK_COLS = 10;
    public static final int BRICK_PADDING = 4;
    public static final int BRICK_OFFSET_TOP = 60;
    public static final int BRICK_OFFSET_LEFT = 10;
    public static final int POINTS_PER_BRICK = 10;

    // Color Configuration - Enhanced Neon Theme
    public static final int[] BACKGROUND_COLOR = {0, 0, 0};           // Deep Black
    public static final int[] PLAYER_COLOR = {0, 255, 255};           // Neon Cyan
    public static final int[] BALL_COLOR = {255, 255, 255};           // Pure White
    public static final int[] TEXT_COLOR = {0, 255, 127};             // Neon Spring Green

    // Expanded Brick Colors - Cool Neon Palette (8 rows)
    public static final int[][] BRICK_COLORS = {
        {255, 0, 102},    // Electric Pink
        {255, 102, 255},  // Electric Purple
        {138, 43, 226},   // Blue Violet
        {0, 191, 255},    // Deep Sky Blue
        {0, 255, 255},    // Electric Cyan
        {57, 255, 20},    // Electric Lime
        {255, 215, 0},    // Electric Gold
        {255, 105, 180}   // Hot Pink
    };
}
