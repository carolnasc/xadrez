package tetris.model;

/**
 * Listener notified when the level changes.
 */
@FunctionalInterface
public interface LevelListener {

    /**
     * Called when the level changes.
     *
     * @param level the new level value
     */
    void onLevelChanged(int level);
}
