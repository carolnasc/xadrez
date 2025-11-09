package tetris.controller;

/**
 * Listener notified when the board state changes and needs repainting.
 */
@FunctionalInterface
public interface BoardChangeListener {

    void onBoardChanged();
}
