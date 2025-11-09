package tetris.model.pieces;

import tetris.model.Tetromino;
import tetris.model.TetrominoType;

/**
 * The O-shaped tetromino.
 */
public final class OPiece extends Tetromino {

    private static final boolean[][] MATRIX = {
            {false, true, true, false},
            {false, true, true, false},
            {false, false, false, false},
            {false, false, false, false}
    };

    public OPiece() {
        super(TetrominoType.O, buildStates(MATRIX));
    }
}
