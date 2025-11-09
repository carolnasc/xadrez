package tetris.view;

import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Displays control instructions for the player.
 */
public class ControlPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    @SuppressWarnings("this-escape")
    public ControlPanel() {
        setLayout(new GridLayout(0, 1));
        setBorder(BorderFactory.createTitledBorder("Controls"));
        setBackground(new Color(30, 30, 30));
        addLabel("←/→: Move");
        addLabel("↓: Soft drop");
        addLabel("↑: Rotate");
        addLabel("Space: Hard drop");
        addLabel("P: Pause/Resume");
        addLabel("R: Restart");
    }

    private void addLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        add(label);
    }
}
