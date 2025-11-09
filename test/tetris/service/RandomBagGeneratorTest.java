package tetris.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.EnumSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

import tetris.model.TetrominoType;

class RandomBagGeneratorTest {

    @Test
    void testEachBagContainsAllPieces() {
        RandomBagGenerator generator = new RandomBagGenerator();
        for (int i = 0; i < 5; i++) {
            Set<TetrominoType> bag = EnumSet.noneOf(TetrominoType.class);
            for (int j = 0; j < TetrominoType.values().length; j++) {
                bag.add(generator.next());
            }
            assertEquals(TetrominoType.values().length, bag.size());
            for (TetrominoType type : TetrominoType.values()) {
                assertTrue(bag.contains(type));
            }
        }
    }
}
