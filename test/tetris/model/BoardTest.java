package tetris.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.Color;
import java.lang.reflect.Field;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import tetris.model.pieces.IPiece;
import tetris.util.Constants;

class BoardTest {

    private Board board;

    @BeforeEach
    void setUp() {
        board = new Board();
    }

    @Test
    void testIsValidMoveRejectsLeftWall() {
        Tetromino piece = new IPiece();
        assertFalse(board.isValidMove(piece, -1, 0, piece.getRotationIndex()));
    }

    @Test
    void testIsValidMoveRejectsRightWall() {
        Tetromino piece = new IPiece();
        assertFalse(board.isValidMove(piece, Constants.BOARD_WIDTH, 0, piece.getRotationIndex()));
    }

    @Test
    void testIsValidMoveRejectsCollisionWithLockedCells() throws Exception {
        setCell(5, Constants.BOARD_HEIGHT - 1, Color.BLUE);
        Tetromino piece = new IPiece();
        piece.setRotationIndex(0);
        assertFalse(board.isValidMove(piece, 4, Constants.BOARD_HEIGHT - 2, piece.getRotationIndex()));
    }

    @Test
    void testClearSingleLine() throws Exception {
        fillRow(Constants.BOARD_HEIGHT - 1);
        int cleared = board.clearLines();
        assertEquals(1, cleared);
    }

    @Test
    void testClearTetris() throws Exception {
        fillRow(Constants.BOARD_HEIGHT - 1);
        fillRow(Constants.BOARD_HEIGHT - 2);
        fillRow(Constants.BOARD_HEIGHT - 3);
        fillRow(Constants.BOARD_HEIGHT - 4);
        int cleared = board.clearLines();
        assertEquals(4, cleared);
        Color[][] snapshot = board.snapshot();
        for (int col = 0; col < Constants.BOARD_WIDTH; col++) {
            assertTrue(snapshot[0][col] == null);
        }
    }

    private void fillRow(int row) throws Exception {
        for (int col = 0; col < Constants.BOARD_WIDTH; col++) {
            setCell(col, row, Color.RED);
        }
    }

    private void setCell(int x, int y, Color color) throws Exception {
        Field field = Board.class.getDeclaredField("grid");
        field.setAccessible(true);
        Color[][] grid = (Color[][]) field.get(board);
        grid[y][x] = color;
    }
}
