package tetris.model;

import java.awt.Color;
import java.awt.Point;

import tetris.util.Constants;

/**
 * Represents the game board grid and handles collision detection and line clearing.
 */
public class Board {

    private final Color[][] grid;

    public Board() {
        grid = new Color[Constants.BOARD_HEIGHT][Constants.BOARD_WIDTH];
    }

    public int getWidth() {
        return Constants.BOARD_WIDTH;
    }

    public int getHeight() {
        return Constants.BOARD_HEIGHT;
    }

    public Color getCell(int x, int y) {
        return grid[y][x];
    }

    public void clear() {
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                grid[row][col] = null;
            }
        }
    }

    /**
     * Determines if a move is valid for the given tetromino.
     *
     * @param tetromino     the tetromino to check
     * @param x             target x position
     * @param y             target y position
     * @param rotationIndex the rotation state to check
     * @return {@code true} if the move is valid
     */
    public boolean isValidMove(Tetromino tetromino, int x, int y, int rotationIndex) {
        Point[] points = tetromino.getRelativePoints(rotationIndex);
        for (Point point : points) {
            int boardX = x + point.x;
            int boardY = y + point.y;
            if (boardX < 0 || boardX >= getWidth()) {
                return false;
            }
            if (boardY >= getHeight()) {
                return false;
            }
            if (boardY >= 0 && grid[boardY][boardX] != null) {
                return false;
            }
        }
        return true;
    }

    /**
     * Locks the tetromino into the board grid.
     *
     * @param tetromino the tetromino to fix
     */
    public boolean fixTetromino(Tetromino tetromino) {
        Point[] blocks = tetromino.getAbsolutePoints();
        Color color = Constants.colorFor(tetromino.getType());
        boolean fullyInside = true;
        for (Point block : blocks) {
            if (block.y < 0) {
                fullyInside = false;
                continue;
            }
            grid[block.y][block.x] = color;
        }
        return fullyInside;
    }

    /**
     * Clears all completed lines and compacts the board.
     *
     * @return the number of cleared lines
     */
    public int clearLines() {
        int cleared = 0;
        for (int row = grid.length - 1; row >= 0; row--) {
            if (isLineComplete(row)) {
                removeLine(row);
                cleared++;
                row++; // re-check same row after compaction
            }
        }
        return cleared;
    }

    private boolean isLineComplete(int row) {
        for (int col = 0; col < grid[row].length; col++) {
            if (grid[row][col] == null) {
                return false;
            }
        }
        return true;
    }

    private void removeLine(int row) {
        for (int y = row; y > 0; y--) {
            System.arraycopy(grid[y - 1], 0, grid[y], 0, grid[y].length);
        }
        for (int col = 0; col < grid[0].length; col++) {
            grid[0][col] = null;
        }
    }

    public Color[][] snapshot() {
        Color[][] copy = new Color[grid.length][grid[0].length];
        for (int row = 0; row < grid.length; row++) {
            System.arraycopy(grid[row], 0, copy[row], 0, grid[row].length);
        }
        return copy;
    }
}
