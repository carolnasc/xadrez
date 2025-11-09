package tetris.view;

import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

import tetris.model.LevelListener;
import tetris.model.ScoreListener;

/**
 * Displays score, level and total lines cleared.
 */
public class ScorePanel extends JPanel implements ScoreListener, LevelListener {

    private static final long serialVersionUID = 1L;

    private final JLabel scoreLabel = new JLabel("Score: 0");
    private final JLabel levelLabel = new JLabel("Level: 1");
    private final JLabel linesLabel = new JLabel("Lines: 0");

    @SuppressWarnings("this-escape")
    public ScorePanel() {
        setLayout(new GridLayout(3, 1, 0, 4));
        setBorder(BorderFactory.createTitledBorder("Status"));
        setBackground(new Color(30, 30, 30));
        scoreLabel.setForeground(Color.WHITE);
        levelLabel.setForeground(Color.WHITE);
        linesLabel.setForeground(Color.WHITE);
        add(scoreLabel);
        add(levelLabel);
        add(linesLabel);
    }

    @Override
    public void onScoreChanged(int score, int lines) {
        scoreLabel.setText("Score: " + score);
        linesLabel.setText("Lines: " + lines);
    }

    @Override
    public void onLevelChanged(int level) {
        levelLabel.setText("Level: " + level);
    }
}
