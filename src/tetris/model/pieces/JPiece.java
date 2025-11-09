package tetris.model.pieces;

import tetris.model.Tetromino;
import tetris.model.TetrominoType;

/**
 * The J-shaped tetromino.
 */
public final class JPiece extends Tetromino {

    private static final boolean[][] MATRIX = {
            {false, false, false, false},
            {true, true, true, false},
            {false, false, true, false},
            {false, false, false, false}
    };

    public JPiece() {
        super(TetrominoType.J, buildStates(MATRIX));
    }
}
