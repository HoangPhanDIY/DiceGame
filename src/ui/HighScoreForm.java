package ui;

import java.awt.BorderLayout;
import javax.swing.*;

public class HighScoreForm extends JFrame {
    private final MainForm mainForm;

    public HighScoreForm(MainForm mainForm) {
        this.mainForm = mainForm;
        setTitle("High Scores");
        setSize(380, 300);
        setLocationRelativeTo(mainForm);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        add(new HighScoreView(), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        JButton btnOk = new JButton("OK");
        btnPanel.add(btnOk);
        add(btnPanel, BorderLayout.SOUTH);

        btnOk.addActionListener(e -> okAction());
    }

    public void okAction() {
        dispose();
        mainForm.setVisible(true);
    }
}