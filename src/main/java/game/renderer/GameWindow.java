/************************************************************
 * File:       GameWindow.java
 * Author(s):  CJ Remillard (cjRem44x on Github)
 *
 * Description: Main game window using Swing. Handles window
 *              creation and management.
 ************************************************************/
package main.java.game.renderer;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyListener;
import main.java.game.config.GameConfig;

public class GameWindow extends JPanel
{
    private JFrame frame;
    private RenderEngine renderEngine;

    public GameWindow(RenderEngine renderEngine)
    {
        this.renderEngine = renderEngine;
        initializeWindow();
    }

    private void initializeWindow()
    {
        // Configure panel
        this.setPreferredSize(new Dimension(
            GameConfig.WINDOW_WIDTH,
            GameConfig.WINDOW_HEIGHT
        ));
        this.setBackground(new Color(
            GameConfig.BACKGROUND_COLOR[0],
            GameConfig.BACKGROUND_COLOR[1],
            GameConfig.BACKGROUND_COLOR[2]
        ));
        this.setLayout(null);
        this.setFocusable(true);
        this.setDoubleBuffered(true);  // Enable double buffering for smooth rendering

        // Configure frame
        frame = new JFrame(GameConfig.WINDOW_TITLE);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.add(this);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Request focus for keyboard input
        frame.setFocusable(true);
        frame.requestFocus();
    }

    @Override
    protected void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        renderEngine.render(g);
    }

    public void addKeyListener(KeyListener listener)
    {
        frame.addKeyListener(listener);
    }

    public void refresh()
    {
        this.repaint();
    }

    public JFrame getFrame()
    {
        return frame;
    }
}
