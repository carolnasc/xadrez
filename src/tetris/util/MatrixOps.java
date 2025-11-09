package tetris.util;

/**
 * Utility helpers for working with boolean matrices representing tetromino shapes.
 */
public final class MatrixOps {

    private MatrixOps() {
    }

    /**
     * Rotates a boolean matrix clockwise.
     *
     * @param matrix the matrix to rotate
     * @return a rotated copy
     */
    public static boolean[][] rotateClockwise(boolean[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        boolean[][] rotated = new boolean[cols][rows];
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                rotated[col][rows - 1 - row] = matrix[row][col];
            }
        }
        return rotated;
    }
}
