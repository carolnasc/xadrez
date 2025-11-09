package tetris.service;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

import tetris.model.TetrominoType;

/**
 * Implements the 7-bag random generator for tetrominoes.
 */
public class RandomBagGenerator {

    private final Deque<TetrominoType> queue = new ArrayDeque<>();

    public RandomBagGenerator() {
        refill();
    }

    /**
     * Draws the next tetromino type from the bag, refilling it when empty.
     *
     * @return the next tetromino type
     */
    public TetrominoType next() {
        if (queue.isEmpty()) {
            refill();
        }
        return queue.removeFirst();
    }

    private void refill() {
        List<TetrominoType> bag = new ArrayList<>();
        Collections.addAll(bag, TetrominoType.values());
        Collections.shuffle(bag);
        queue.addAll(bag);
    }
}
