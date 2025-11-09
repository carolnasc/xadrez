package tetris.controller;

import java.util.ArrayList;
import java.util.List;

import javax.swing.Timer;

import tetris.model.Board;
import tetris.model.GameState;
import tetris.model.Level;
import tetris.model.Score;
import tetris.model.Tetromino;
import tetris.service.TetrominoFactory;

/**
 * Core game engine orchestrating the board, scoring and piece management.
 */
public class GameEngine {

    private final Board board;
    private final Score score;
    private final Level level;
    private final TetrominoFactory factory;
    private final boolean timerEnabled;
    private final List<BoardChangeListener> boardListeners = new ArrayList<>();
    private final List<NextPieceListener> nextPieceListeners = new ArrayList<>();
    private final List<GameStateListener> stateListeners = new ArrayList<>();
    private Timer timer;
    private Tetromino currentPiece;
    private Tetromino nextPiece;
    private GameState state = GameState.PAUSED;

    public GameEngine() {
        this(true, new TetrominoFactory());
    }

    @SuppressWarnings("this-escape")
    public GameEngine(boolean enableTimer, TetrominoFactory factory) {
        this.timerEnabled = enableTimer;
        this.factory = factory;
        this.board = new Board();
        this.score = new Score();
        this.level = new Level();
        if (timerEnabled) {
            timer = new Timer(Level.dropDelayMillis(level.getLevel()), e -> updateGame());
            timer.setInitialDelay(Level.dropDelayMillis(level.getLevel()));
        }
        level.addListener(l -> adjustTimerDelay());
    }

    /**
     * Starts a new game session.
     */
    public void start() {
        restart();
    }

    /**
     * Advances the game by one tick.
     */
    public void updateGame() {
        if (state != GameState.PLAYING || currentPiece == null) {
            return;
        }
        int newY = currentPiece.getY() + 1;
        if (board.isValidMove(currentPiece, currentPiece.getX(), newY, currentPiece.getRotationIndex())) {
            currentPiece.setY(newY);
            notifyBoardChanged();
        } else {
            lockPiece();
        }
    }

    public void moveLeft() {
        if (!isControllable()) {
            return;
        }
        int newX = currentPiece.getX() - 1;
        if (board.isValidMove(currentPiece, newX, currentPiece.getY(), currentPiece.getRotationIndex())) {
            currentPiece.setX(newX);
            notifyBoardChanged();
        }
    }

    public void moveRight() {
        if (!isControllable()) {
            return;
        }
        int newX = currentPiece.getX() + 1;
        if (board.isValidMove(currentPiece, newX, currentPiece.getY(), currentPiece.getRotationIndex())) {
            currentPiece.setX(newX);
            notifyBoardChanged();
        }
    }

    public void softDrop() {
        if (!isControllable()) {
            return;
        }
        updateGame();
    }

    public void hardDrop() {
        if (!isControllable()) {
            return;
        }
        while (board.isValidMove(currentPiece, currentPiece.getX(), currentPiece.getY() + 1,
                currentPiece.getRotationIndex())) {
            currentPiece.setY(currentPiece.getY() + 1);
        }
        lockPiece();
    }

    public void rotateClockwise() {
        if (!isControllable()) {
            return;
        }
        int newRotation = currentPiece.nextRotationIndex();
        int x = currentPiece.getX();
        int y = currentPiece.getY();
        if (board.isValidMove(currentPiece, x, y, newRotation)) {
            currentPiece.setRotationIndex(newRotation);
            notifyBoardChanged();
            return;
        }
        if (board.isValidMove(currentPiece, x - 1, y, newRotation)) {
            currentPiece.setX(x - 1);
            currentPiece.setRotationIndex(newRotation);
            notifyBoardChanged();
            return;
        }
        if (board.isValidMove(currentPiece, x + 1, y, newRotation)) {
            currentPiece.setX(x + 1);
            currentPiece.setRotationIndex(newRotation);
            notifyBoardChanged();
        }
    }

    public void pause() {
        if (state != GameState.PLAYING) {
            return;
        }
        state = GameState.PAUSED;
        if (timerEnabled) {
            timer.stop();
        }
        notifyStateChanged();
    }

    public void resume() {
        if (state != GameState.PAUSED) {
            return;
        }
        state = GameState.PLAYING;
        if (timerEnabled) {
            timer.start();
        }
        notifyStateChanged();
    }

    public void togglePause() {
        if (state == GameState.PLAYING) {
            pause();
        } else if (state == GameState.PAUSED) {
            resume();
        }
    }

    /**
     * Resets the game without closing the application window.
     */
    public void restart() {
        board.clear();
        score.reset();
        level.reset();
        state = GameState.PLAYING;
        if (timerEnabled) {
            timer.stop();
            timer.setDelay(Level.dropDelayMillis(level.getLevel()));
            timer.setInitialDelay(Level.dropDelayMillis(level.getLevel()));
        }
        nextPiece = factory.next();
        nextPiece.reset();
        notifyNextPieceChanged();
        spawnNextPiece();
        if (timerEnabled) {
            timer.start();
        }
        notifyStateChanged();
    }

    private void spawnNextPiece() {
        currentPiece = nextPiece;
        currentPiece.reset();
        if (!board.isValidMove(currentPiece, currentPiece.getX(), currentPiece.getY(),
                currentPiece.getRotationIndex())) {
            state = GameState.GAME_OVER;
            if (timerEnabled) {
                timer.stop();
            }
            notifyBoardChanged();
            notifyStateChanged();
            return;
        }
        nextPiece = factory.next();
        nextPiece.reset();
        notifyNextPieceChanged();
        notifyBoardChanged();
    }

    private void lockPiece() {
        boolean inside = board.fixTetromino(currentPiece);
        int cleared = board.clearLines();
        score.onLinesCleared(cleared, level.getLevel());
        level.maybeLevelUp(score.getLines());
        adjustTimerDelay();
        if (!inside) {
            state = GameState.GAME_OVER;
            if (timerEnabled) {
                timer.stop();
            }
            notifyBoardChanged();
            notifyStateChanged();
        } else {
            spawnNextPiece();
        }
    }

    private void adjustTimerDelay() {
        if (timerEnabled && timer != null) {
            timer.setDelay(Level.dropDelayMillis(level.getLevel()));
        }
    }

    private boolean isControllable() {
        return state == GameState.PLAYING && currentPiece != null;
    }

    public Board getBoard() {
        return board;
    }

    public Tetromino getCurrentPiece() {
        return currentPiece;
    }

    public Score getScore() {
        return score;
    }

    public Level getLevel() {
        return level;
    }

    public GameState getState() {
        return state;
    }

    public void addBoardChangeListener(BoardChangeListener listener) {
        boardListeners.add(listener);
    }

    public void addNextPieceListener(NextPieceListener listener) {
        nextPieceListeners.add(listener);
    }

    public void addStateListener(GameStateListener listener) {
        stateListeners.add(listener);
    }

    private void notifyBoardChanged() {
        for (BoardChangeListener listener : new ArrayList<>(boardListeners)) {
            listener.onBoardChanged();
        }
    }

    private void notifyNextPieceChanged() {
        if (nextPiece == null) {
            return;
        }
        Tetromino preview = factory.create(nextPiece.getType());
        for (NextPieceListener listener : new ArrayList<>(nextPieceListeners)) {
            listener.onNextPieceChanged(preview);
        }
    }

    private void notifyStateChanged() {
        for (GameStateListener listener : new ArrayList<>(stateListeners)) {
            listener.onGameStateChanged(state);
        }
    }
}
