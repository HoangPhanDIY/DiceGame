package ui;

import core.Player;
import java.awt.BorderLayout;
import java.awt.Font;
import java.util.Observable;
import java.util.Observer;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

@SuppressWarnings("deprecation")
public class PlayerView extends JPanel implements Observer {
    private final JLabel lblTurn;
    private final JLabel lblScore;

    public PlayerView(Player player) {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        lblTurn = new JLabel("Turn: " + player.getTurn());
        lblScore = new JLabel("Score: " + player.getScore());
        lblTurn.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblScore.setFont(new Font("SansSerif", Font.BOLD, 14));

        add(lblTurn, BorderLayout.WEST);
        add(lblScore, BorderLayout.EAST);
        player.addObserver(this);
    }

    @Override
    public void update(Observable o, Object arg) {
        if (o instanceof Player) {
            Player player = (Player) o;
            lblTurn.setText("Turn: " + player.getTurn());
            lblScore.setText("Score: " + player.getScore());
        }
    }
}