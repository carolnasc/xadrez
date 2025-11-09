package tetris.model.pieces;

import tetris.model.Tetromino;
import tetris.model.TetrominoType;

/**
 * The I-shaped tetromino.
 */
public final class IPiece extends Tetromino {

    private static final boolean[][] MATRIX = {
            {false, false, false, false},
            {true, true, true, true},
            {false, false, false, false},
            {false, false, false, false}
    };

    public IPiece() {
        super(TetrominoType.I, buildStates(MATRIX));
    }
}
