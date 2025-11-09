package tetris.util;

import java.awt.Color;
import java.util.EnumMap;
import java.util.Map;

import tetris.model.TetrominoType;

/**
 * Centralized constants used across the Tetris game.
 */
public final class Constants {

    private Constants() {
    }

    public static final int BOARD_WIDTH = 10;
    public static final int BOARD_HEIGHT = 20;
    public static final int CELL_SIZE = 30;
    public static final int BORDER_THICKNESS = 2;
    public static final int NEXT_PANEL_SIZE = 6;
    public static final int LINES_PER_LEVEL = 10;

    public static final int SCORE_SINGLE = 40;
    public static final int SCORE_DOUBLE = 100;
    public static final int SCORE_TRIPLE = 300;
    public static final int SCORE_TETRIS = 1200;

    public static final int DELAY_LOW = 1000;
    public static final int DELAY_MEDIUM = 700;
    public static final int DELAY_HIGH = 400;

    public static final int SPAWN_X = BOARD_WIDTH / 2 - 2;
    public static final int SPAWN_Y = -2;

    public static final Color BOARD_BACKGROUND = new Color(18, 18, 18);
    public static final Color GRID_COLOR = new Color(45, 45, 45);

    private static final Map<TetrominoType, Color> COLORS = new EnumMap<>(TetrominoType.class);

    static {
        COLORS.put(TetrominoType.I, new Color(0, 255, 255));
        COLORS.put(TetrominoType.O, new Color(255, 255, 0));
        COLORS.put(TetrominoType.T, new Color(128, 0, 128));
        COLORS.put(TetrominoType.S, new Color(0, 255, 0));
        COLORS.put(TetrominoType.Z, new Color(255, 0, 0));
        COLORS.put(TetrominoType.J, new Color(0, 0, 255));
        COLORS.put(TetrominoType.L, new Color(255, 165, 0));
    }

    /**
     * Resolves the color associated with the given tetromino type.
     *
     * @param type the tetromino type
     * @return the display color for the type
     */
    public static Color colorFor(TetrominoType type) {
        return COLORS.get(type);
    }
}
