package tetris.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.Color;
import java.lang.reflect.Field;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

import org.junit.jupiter.api.Test;

import tetris.model.Board;
import tetris.model.GameState;
import tetris.model.Score;
import tetris.model.Tetromino;
import tetris.model.TetrominoType;
import tetris.util.Constants;

class GameEngineTest {

    @Test
    void testWallKickAllowsRotationAgainstWall() {
        GameEngine engine = new GameEngine(false, new FixedFactory(TetrominoType.J, TetrominoType.O));
        engine.start();
        for (int i = 0; i < 6; i++) {
            engine.moveLeft();
        }
        int beforeX = engine.getCurrentPiece().getX();
        engine.rotateClockwise();
        Tetromino piece = engine.getCurrentPiece();
        assertTrue(piece.getX() >= 0);
        assertTrue(engine.getBoard().isValidMove(piece, piece.getX(), piece.getY(), piece.getRotationIndex()));
        assertTrue(piece.getX() >= beforeX - 1);
    }

    @Test
    void testGameOverWhenSpawnBlocked() throws Exception {
        GameEngine engine = new GameEngine(false, new FixedFactory(TetrominoType.O, TetrominoType.I));
        engine.start();
        fillRow(engine.getBoard(), 0);
        engine.hardDrop();
        assertEquals(GameState.GAME_OVER, engine.getState());
    }

    @Test
    void testIntegrationHardDropClearsLineAndLevelsUp() throws Exception {
        GameEngine engine = new GameEngine(false, new FixedFactory(TetrominoType.I, TetrominoType.I));
        engine.start();
        setLines(engine.getScore(), Constants.LINES_PER_LEVEL - 1);
        fillRowExcept(engine.getBoard(), Constants.BOARD_HEIGHT - 1, 3, 6);
        engine.hardDrop();
        assertEquals(40, engine.getScore().getScore());
        assertEquals(Constants.LINES_PER_LEVEL, engine.getScore().getLines());
        assertEquals(2, engine.getLevel().getLevel());
        Color[][] snapshot = engine.getBoard().snapshot();
        for (int col = 0; col < Constants.BOARD_WIDTH; col++) {
            assertTrue(snapshot[Constants.BOARD_HEIGHT - 1][col] == null);
        }
    }

    private void fillRow(Board board, int row) throws Exception {
        for (int col = 0; col < Constants.BOARD_WIDTH; col++) {
            setCell(board, col, row, Color.GRAY);
        }
    }

    private void fillRowExcept(Board board, int row, int startExclusive, int endExclusive) throws Exception {
        for (int col = 0; col < Constants.BOARD_WIDTH; col++) {
            if (col >= startExclusive && col <= endExclusive) {
                continue;
            }
            setCell(board, col, row, Color.CYAN);
        }
    }

    private void setCell(Board board, int x, int y, Color color) throws Exception {
        Field field = Board.class.getDeclaredField("grid");
        field.setAccessible(true);
        Color[][] grid = (Color[][]) field.get(board);
        grid[y][x] = color;
    }

    private void setLines(Score score, int lines) throws Exception {
        Field field = Score.class.getDeclaredField("lines");
        field.setAccessible(true);
        field.setInt(score, lines);
    }

    private static class FixedFactory extends tetris.service.TetrominoFactory {

        private final Queue<TetrominoType> queue;

        FixedFactory(TetrominoType... types) {
            super(new tetris.service.RandomBagGenerator());
            this.queue = new ArrayDeque<>(Arrays.asList(types));
        }

        @Override
        public Tetromino next() {
            TetrominoType type = queue.remove();
            return create(type);
        }
    }
}
