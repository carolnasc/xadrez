package tetris.model;

/**
 * Listener notified whenever the score or lines count changes.
 */
@FunctionalInterface
public interface ScoreListener {

    /**
     * Called when the score state changes.
     *
     * @param score the new score value
     * @param lines the total lines cleared
     */
    void onScoreChanged(int score, int lines);
}
