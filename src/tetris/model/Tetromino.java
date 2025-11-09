package tetris.model;

import java.awt.Point;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import tetris.util.Constants;
import tetris.util.MatrixOps;

/**
 * Base class for tetromino pieces.
 */
public abstract class Tetromino {

    private final TetrominoType type;
    private final List<Point[]> rotationStates;
    private int rotationIndex;
    private int x;
    private int y;

    protected Tetromino(TetrominoType type, List<Point[]> rotationStates) {
        this.type = type;
        this.rotationStates = new ArrayList<>(rotationStates);
        reset();
    }

    /**
     * Resets the piece to its spawn configuration.
     */
    public final void reset() {
        this.rotationIndex = 0;
        this.x = Constants.SPAWN_X;
        this.y = Constants.SPAWN_Y;
    }

    public TetrominoType getType() {
        return type;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getRotationIndex() {
        return rotationIndex;
    }

    public void setRotationIndex(int rotationIndex) {
        this.rotationIndex = rotationIndex % rotationStates.size();
        if (this.rotationIndex < 0) {
            this.rotationIndex += rotationStates.size();
        }
    }

    public int nextRotationIndex() {
        return (rotationIndex + 1) % rotationStates.size();
    }

    public void rotateClockwise() {
        rotationIndex = nextRotationIndex();
    }

    public List<Point[]> getRotationStates() {
        return Collections.unmodifiableList(rotationStates);
    }

    public Point[] getRelativePoints(int rotation) {
        Point[] template = rotationStates.get(rotation % rotationStates.size());
        Point[] copy = new Point[template.length];
        for (int i = 0; i < template.length; i++) {
            Point p = template[i];
            copy[i] = new Point(p);
        }
        return copy;
    }

    public Point[] getAbsolutePoints() {
        Point[] relative = getRelativePoints(rotationIndex);
        for (Point point : relative) {
            point.translate(x, y);
        }
        return relative;
    }

    protected static List<Point[]> buildStates(boolean[][] baseMatrix) {
        List<Point[]> states = new ArrayList<>();
        boolean[][] current = baseMatrix;
        Set<String> seen = new LinkedHashSet<>();
        for (int i = 0; i < 4; i++) {
            Point[] points = matrixToPoints(current);
            String signature = signature(points);
            if (seen.add(signature)) {
                states.add(points);
            }
            current = MatrixOps.rotateClockwise(current);
        }
        return states;
    }

    private static Point[] matrixToPoints(boolean[][] matrix) {
        List<Point> points = new ArrayList<>();
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                if (matrix[row][col]) {
                    points.add(new Point(col, row));
                }
            }
        }
        return points.toArray(new Point[0]);
    }

    private static String signature(Point[] points) {
        StringBuilder builder = new StringBuilder();
        for (Point point : points) {
            builder.append(point.x).append(':').append(point.y).append(';');
        }
        return builder.toString();
    }
}
