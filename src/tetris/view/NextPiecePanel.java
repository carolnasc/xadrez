package tetris.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;

import javax.swing.BorderFactory;
import javax.swing.JPanel;

import tetris.controller.NextPieceListener;
import tetris.model.Tetromino;
import tetris.model.TetrominoType;
import tetris.util.Constants;

/**
 * Renders a preview of the upcoming tetromino.
 */
public class NextPiecePanel extends JPanel implements NextPieceListener {

    private static final long serialVersionUID = 1L;

    private TetrominoType type;
    private Point[] previewPoints = new Point[0];

    @SuppressWarnings("this-escape")
    public NextPiecePanel() {
        setPreferredSize(new Dimension(Constants.NEXT_PANEL_SIZE * Constants.CELL_SIZE,
                Constants.NEXT_PANEL_SIZE * Constants.CELL_SIZE));
        setBackground(new Color(30, 30, 30));
        setBorder(BorderFactory.createTitledBorder("Next"));
        setDoubleBuffered(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (type == null) {
            return;
        }
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setColor(Constants.colorFor(type));
        int cellSize = Constants.CELL_SIZE;
        int minX = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxY = Integer.MIN_VALUE;
        for (Point point : previewPoints) {
            minX = Math.min(minX, point.x);
            maxX = Math.max(maxX, point.x);
            minY = Math.min(minY, point.y);
            maxY = Math.max(maxY, point.y);
        }
        int pieceWidth = (maxX - minX + 1) * cellSize;
        int pieceHeight = (maxY - minY + 1) * cellSize;
        int offsetX = (getWidth() - pieceWidth) / 2;
        int offsetY = (getHeight() - pieceHeight) / 2;
        for (Point point : previewPoints) {
            int px = offsetX + (point.x - minX) * cellSize;
            int py = offsetY + (point.y - minY) * cellSize;
            g2d.fillRect(px + 1, py + 1, cellSize - 2, cellSize - 2);
        }
        g2d.dispose();
    }

    @Override
    public void onNextPieceChanged(Tetromino nextPiece) {
        this.type = nextPiece.getType();
        this.previewPoints = nextPiece.getRelativePoints(nextPiece.getRotationIndex());
        repaint();
    }
}
