package tetris.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import tetris.util.Constants;

class LevelTest {

    @Test
    void testLevelAdvancesEveryTenLines() {
        Level level = new Level();
        level.maybeLevelUp(0);
        assertEquals(1, level.getLevel());
        level.maybeLevelUp(Constants.LINES_PER_LEVEL);
        assertEquals(2, level.getLevel());
        level.maybeLevelUp(Constants.LINES_PER_LEVEL * 3);
        assertEquals(4, level.getLevel());
    }

    @Test
    void testDropDelayMapping() {
        assertEquals(1000, Level.dropDelayMillis(1));
        assertEquals(700, Level.dropDelayMillis(4));
        assertEquals(400, Level.dropDelayMillis(7));
    }
}
