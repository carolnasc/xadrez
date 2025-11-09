package tetris.controller;

import tetris.model.GameState;

/**
 * Listener notified when the game state changes.
 */
@FunctionalInterface
public interface GameStateListener {

    void onGameStateChanged(GameState state);
}
