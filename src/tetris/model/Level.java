package tetris.model;

import java.util.ArrayList;
import java.util.List;

import tetris.util.Constants;

/**
 * Tracks the player's level and computes drop speed.
 */
public class Level {

    private final List<LevelListener> listeners = new ArrayList<>();
    private int level = 1;

    public int getLevel() {
        return level;
    }

    /**
     * Registers a listener for level updates.
     *
     * @param listener the listener to add
     */
    public void addListener(LevelListener listener) {
        listeners.add(listener);
    }

    public void removeListener(LevelListener listener) {
        listeners.remove(listener);
    }

    /**
     * Updates the level based on the total number of lines cleared.
     *
     * @param totalLines the total lines cleared so far
     */
    public void maybeLevelUp(int totalLines) {
        int newLevel = Math.max(1, 1 + totalLines / Constants.LINES_PER_LEVEL);
        if (newLevel != level) {
            level = newLevel;
            notifyListeners();
        }
    }

    /**
     * Resets the level back to one.
     */
    public void reset() {
        level = 1;
        notifyListeners();
    }

    /**
     * Computes the drop delay for a given level.
     *
     * @param level the level to evaluate
     * @return the drop delay in milliseconds
     */
    public static int dropDelayMillis(int level) {
        if (level <= 3) {
            return Constants.DELAY_LOW;
        }
        if (level <= 6) {
            return Constants.DELAY_MEDIUM;
        }
        return Constants.DELAY_HIGH;
    }

    private void notifyListeners() {
        for (LevelListener listener : new ArrayList<>(listeners)) {
            listener.onLevelChanged(level);
        }
    }
}
