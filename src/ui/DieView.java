package ui;

import core.Die;
import java.awt.Font;
import java.util.Observable;
import java.util.Observer;
import javax.swing.JLabel;
import javax.swing.JPanel;

@SuppressWarnings("deprecation")
public class DieView extends JPanel implements Observer {
    private final String title;
    private final JLabel lblValue;

    public DieView(String title, Die die) {
        this.title = title;
        this.lblValue = new JLabel(title + ": " + die.getFaceValue());
        this.lblValue.setFont(new Font("SansSerif", Font.BOLD, 16));
        add(lblValue);
        die.addObserver(this);
    }

    @Override
    public void update(Observable o, Object arg) {
        if (o instanceof Die) {
            Die die = (Die) o;
            lblValue.setText(title + ": " + die.getFaceValue());
        }
    }
}