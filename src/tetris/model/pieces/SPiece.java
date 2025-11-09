package tetris.model.pieces;

import tetris.model.Tetromino;
import tetris.model.TetrominoType;

/**
 * The S-shaped tetromino.
 */
public final class SPiece extends Tetromino {

    private static final boolean[][] MATRIX = {
            {false, false, false, false},
            {false, true, true, false},
            {true, true, false, false},
            {false, false, false, false}
    };

    public SPiece() {
        super(TetrominoType.S, buildStates(MATRIX));
    }
}
