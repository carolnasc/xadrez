package tetris.controller;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import tetris.model.GameState;

/**
 * Handles keyboard input for the game.
 */
public class InputHandler extends KeyAdapter {

    private final GameEngine engine;

    public InputHandler(GameEngine engine) {
        this.engine = engine;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        if (keyCode == KeyEvent.VK_P) {
            engine.togglePause();
            return;
        }
        if (keyCode == KeyEvent.VK_R) {
            engine.restart();
            return;
        }
        if (engine.getState() != GameState.PLAYING) {
            return;
        }
        switch (keyCode) {
            case KeyEvent.VK_LEFT:
                engine.moveLeft();
                break;
            case KeyEvent.VK_RIGHT:
                engine.moveRight();
                break;
            case KeyEvent.VK_DOWN:
                engine.softDrop();
                break;
            case KeyEvent.VK_UP:
                engine.rotateClockwise();
                break;
            case KeyEvent.VK_SPACE:
                engine.hardDrop();
                break;
            default:
                break;
        }
    }
}
