package tetris;

import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import tetris.controller.GameEngine;
import tetris.controller.InputHandler;
import tetris.view.ControlPanel;
import tetris.view.GamePanel;
import tetris.view.NextPiecePanel;
import tetris.view.ScorePanel;

/**
 * Application entry point that wires the MVC components together.
 */
public final class App {

    private App() {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(App::createAndShowUI);
    }

    private static void createAndShowUI() {
        GameEngine engine = new GameEngine();
        GamePanel gamePanel = new GamePanel(engine);
        ScorePanel scorePanel = new ScorePanel();
        NextPiecePanel nextPiecePanel = new NextPiecePanel();
        ControlPanel controlPanel = new ControlPanel();

        JFrame frame = new JFrame("Tetris");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));
        frame.add(gamePanel, BorderLayout.CENTER);

        JPanel sidePanel = new JPanel();
        sidePanel.setLayout(new BoxLayout(sidePanel, BoxLayout.Y_AXIS));
        sidePanel.setBackground(new Color(24, 24, 24));
        scorePanel.setAlignmentX(0.5f);
        nextPiecePanel.setAlignmentX(0.5f);
        sidePanel.add(scorePanel);
        sidePanel.add(Box.createVerticalStrut(10));
        sidePanel.add(nextPiecePanel);
        frame.add(sidePanel, BorderLayout.EAST);
        frame.add(controlPanel, BorderLayout.SOUTH);

        InputHandler inputHandler = new InputHandler(engine);
        frame.addKeyListener(inputHandler);

        engine.addBoardChangeListener(gamePanel);
        engine.addStateListener(gamePanel);
        engine.addNextPieceListener(nextPiecePanel);
        engine.getScore().addListener(scorePanel);
        engine.getLevel().addListener(scorePanel);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setVisible(true);
        frame.requestFocusInWindow();

        engine.start();
    }
}
