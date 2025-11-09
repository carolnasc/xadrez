package tetris.model.pieces;

import tetris.model.Tetromino;
import tetris.model.TetrominoType;

/**
 * The Z-shaped tetromino.
 */
public final class ZPiece extends Tetromino {

    private static final boolean[][] MATRIX = {
            {false, false, false, false},
            {true, true, false, false},
            {false, true, true, false},
            {false, false, false, false}
    };

    public ZPiece() {
        super(TetrominoType.Z, buildStates(MATRIX));
    }
}
