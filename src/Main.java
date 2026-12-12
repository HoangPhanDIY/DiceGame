import core.DiceGame;
import db.FileKit;
import javax.swing.SwingUtilities;
import ui.MainForm;

public class Main {
    public static void main(String[] args) {
        DiceGame.getInstance().initDB(new FileKit());

        SwingUtilities.invokeLater(() -> {
            new MainForm().setVisible(true);
        });
    }
}