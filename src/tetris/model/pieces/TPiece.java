package tetris.model.pieces;

import tetris.model.Tetromino;
import tetris.model.TetrominoType;

/**
 * The T-shaped tetromino.
 */
public final class TPiece extends Tetromino {

    private static final boolean[][] MATRIX = {
            {false, false, false, false},
            {true, true, true, false},
            {false, true, false, false},
            {false, false, false, false}
    };

    public TPiece() {
        super(TetrominoType.T, buildStates(MATRIX));
    }
}
