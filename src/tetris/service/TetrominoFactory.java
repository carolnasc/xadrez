package tetris.service;

import tetris.model.Tetromino;
import tetris.model.TetrominoType;
import tetris.model.pieces.IPiece;
import tetris.model.pieces.JPiece;
import tetris.model.pieces.LPiece;
import tetris.model.pieces.OPiece;
import tetris.model.pieces.SPiece;
import tetris.model.pieces.TPiece;
import tetris.model.pieces.ZPiece;

/**
 * Factory responsible for producing tetromino instances using the 7-bag generator.
 */
public class TetrominoFactory {

    private final RandomBagGenerator generator;

    public TetrominoFactory() {
        this(new RandomBagGenerator());
    }

    public TetrominoFactory(RandomBagGenerator generator) {
        this.generator = generator;
    }

    /**
     * Produces the next tetromino instance.
     *
     * @return a fresh tetromino
     */
    public Tetromino next() {
        TetrominoType type = generator.next();
        return create(type);
    }

    /**
     * Creates a tetromino for the supplied type.
     *
     * @param type the tetromino type
     * @return the created tetromino
     */
    public Tetromino create(TetrominoType type) {
        switch (type) {
            case I:
                return new IPiece();
            case O:
                return new OPiece();
            case T:
                return new TPiece();
            case S:
                return new SPiece();
            case Z:
                return new ZPiece();
            case J:
                return new JPiece();
            case L:
                return new LPiece();
            default:
                throw new IllegalArgumentException("Unsupported type: " + type);
        }
    }
}
