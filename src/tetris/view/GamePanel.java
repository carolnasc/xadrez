package tetris.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;

import javax.swing.JPanel;

import tetris.controller.BoardChangeListener;
import tetris.controller.GameEngine;
import tetris.controller.GameStateListener;
import tetris.model.GameState;
import tetris.model.Tetromino;
import tetris.util.Constants;

/**
 * Renders the game board and current piece.
 */
public class GamePanel extends JPanel implements BoardChangeListener, GameStateListener {

    private static final long serialVersionUID = 1L;

    private final transient GameEngine engine;

    @SuppressWarnings("this-escape")
    public GamePanel(GameEngine engine) {
        this.engine = engine;
        setPreferredSize(new Dimension(Constants.BOARD_WIDTH * Constants.CELL_SIZE,
                Constants.BOARD_HEIGHT * Constants.CELL_SIZE));
        setBackground(Constants.BOARD_BACKGROUND);
        setDoubleBuffered(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();
        drawGrid(g2d);
        drawLockedCells(g2d);
        drawCurrentPiece(g2d);
        drawOverlayIfNeeded(g2d);
        g2d.dispose();
    }

    private void drawGrid(Graphics2D g2d) {
        g2d.setColor(Constants.GRID_COLOR);
        for (int x = 0; x <= Constants.BOARD_WIDTH; x++) {
            int px = x * Constants.CELL_SIZE;
            g2d.drawLine(px, 0, px, Constants.BOARD_HEIGHT * Constants.CELL_SIZE);
        }
        for (int y = 0; y <= Constants.BOARD_HEIGHT; y++) {
            int py = y * Constants.CELL_SIZE;
            g2d.drawLine(0, py, Constants.BOARD_WIDTH * Constants.CELL_SIZE, py);
        }
    }

    private void drawLockedCells(Graphics2D g2d) {
        java.awt.Color[][] snapshot = engine.getBoard().snapshot();
        for (int row = 0; row < snapshot.length; row++) {
            for (int col = 0; col < snapshot[row].length; col++) {
                Color color = snapshot[row][col];
                if (color != null) {
                    fillCell(g2d, col, row, color);
                }
            }
        }
    }

    private void drawCurrentPiece(Graphics2D g2d) {
        Tetromino piece = engine.getCurrentPiece();
        if (piece == null) {
            return;
        }
        Point[] blocks = piece.getAbsolutePoints();
        Color color = Constants.colorFor(piece.getType());
        for (Point block : blocks) {
            if (block.y < 0) {
                continue;
            }
            fillCell(g2d, block.x, block.y, color);
        }
    }

    private void fillCell(Graphics2D g2d, int x, int y, Color color) {
        int px = x * Constants.CELL_SIZE;
        int py = y * Constants.CELL_SIZE;
        g2d.setColor(color);
        g2d.fillRect(px + 1, py + 1, Constants.CELL_SIZE - 2, Constants.CELL_SIZE - 2);
    }

    private void drawOverlayIfNeeded(Graphics2D g2d) {
        GameState state = engine.getState();
        String message = null;
        if (state == GameState.PAUSED) {
            message = "Paused";
        } else if (state == GameState.GAME_OVER) {
            message = "Game Over — Press R";
        }
        if (message == null) {
            return;
        }
        g2d.setColor(new Color(0, 0, 0, 170));
        g2d.fillRect(0, 0, getWidth(), getHeight());
        g2d.setColor(Color.WHITE);
        Font font = getFont().deriveFont(Font.BOLD, 28f);
        g2d.setFont(font);
        FontMetrics metrics = g2d.getFontMetrics(font);
        int textWidth = metrics.stringWidth(message);
        int x = (getWidth() - textWidth) / 2;
        int y = getHeight() / 2;
        g2d.drawString(message, x, y);
    }

    @Override
    public void onBoardChanged() {
        repaint();
    }

    @Override
    public void onGameStateChanged(GameState state) {
        repaint();
    }
}
