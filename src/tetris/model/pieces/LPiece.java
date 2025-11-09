package tetris.model.pieces;

import tetris.model.Tetromino;
import tetris.model.TetrominoType;

/**
 * The L-shaped tetromino.
 */
public final class LPiece extends Tetromino {

    private static final boolean[][] MATRIX = {
            {false, false, false, false},
            {true, true, true, false},
            {true, false, false, false},
            {false, false, false, false}
    };

    public LPiece() {
        super(TetrominoType.L, buildStates(MATRIX));
    }
}
