package tetris.controller;

import tetris.model.Tetromino;

/**
 * Listener notified when the next tetromino changes.
 */
@FunctionalInterface
public interface NextPieceListener {

    void onNextPieceChanged(Tetromino nextPiece);
}
