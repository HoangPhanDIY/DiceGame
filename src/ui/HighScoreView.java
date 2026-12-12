package ui;

import core.Entry;
import db.HighScore;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class HighScoreView extends JPanel {
    public HighScoreView() {
        setLayout(new BorderLayout());
        String[] columns = {"Hạng", "Người chơi", "Điểm số"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        if (HighScore.getInstance() != null) {
            List<Entry> list = HighScore.getInstance().getEntries();
            int rank = 1;
            for (Entry e : list) {
                model.addRow(new Object[]{rank++, e.getName(), e.getScore()});
            }
        }

        JTable table = new JTable(model);
        table.setEnabled(false);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }
}