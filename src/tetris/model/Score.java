package tetris.model;

import java.util.ArrayList;
import java.util.List;

import tetris.util.Constants;

/**
 * Holds the player's score and lines cleared.
 */
public class Score {

    private final List<ScoreListener> listeners = new ArrayList<>();
    private int score;
    private int lines;

    /**
     * Registers a listener for score changes.
     *
     * @param listener the listener to add
     */
    public void addListener(ScoreListener listener) {
        listeners.add(listener);
    }

    /**
     * Removes a previously registered listener.
     *
     * @param listener the listener to remove
     */
    public void removeListener(ScoreListener listener) {
        listeners.remove(listener);
    }

    /**
     * Called when lines are cleared so that the score can be updated according to the
     * Tetris guideline scoring table.
     *
     * @param cleared the number of lines cleared at once
     * @param level   the current level multiplier
     */
    public void onLinesCleared(int cleared, int level) {
        if (cleared <= 0) {
            return;
        }
        int base;
        switch (cleared) {
            case 1:
                base = Constants.SCORE_SINGLE;
                break;
            case 2:
                base = Constants.SCORE_DOUBLE;
                break;
            case 3:
                base = Constants.SCORE_TRIPLE;
                break;
            case 4:
                base = Constants.SCORE_TETRIS;
                break;
            default:
                base = 0;
        }
        int points = base * Math.max(level, 1);
        if (points > 0) {
            score += points;
        }
        lines += cleared;
        notifyListeners();
    }

    /**
     * Adds raw points to the score.
     *
     * @param points the points to add
     */
    public void addScore(int points) {
        if (points <= 0) {
            return;
        }
        score += points;
        notifyListeners();
    }

    /**
     * Resets both score and lines cleared.
     */
    public void reset() {
        score = 0;
        lines = 0;
        notifyListeners();
    }

    public int getScore() {
        return score;
    }

    public int getLines() {
        return lines;
    }

    private void notifyListeners() {
        for (ScoreListener listener : new ArrayList<>(listeners)) {
            listener.onScoreChanged(score, lines);
        }
    }
}
