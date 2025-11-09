package tetris.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScoreTest {

    @Test
    void testScoringTableAppliesLevelMultiplier() {
        Score score = new Score();
        score.onLinesCleared(1, 1);
        assertEquals(40, score.getScore());
        assertEquals(1, score.getLines());

        score.onLinesCleared(2, 2);
        assertEquals(40 + 200, score.getScore());
        assertEquals(3, score.getLines());

        score.onLinesCleared(3, 3);
        assertEquals(40 + 200 + 900, score.getScore());
        assertEquals(6, score.getLines());

        score.onLinesCleared(4, 4);
        assertEquals(40 + 200 + 900 + 4800, score.getScore());
        assertEquals(10, score.getLines());
    }

    @Test
    void testAddScoreAddsRawPoints() {
        Score score = new Score();
        score.addScore(50);
        assertEquals(50, score.getScore());
        score.addScore(0);
        assertEquals(50, score.getScore());
    }
}
