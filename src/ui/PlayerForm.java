package ui;

import core.DiceGame;
import java.awt.*;
import javax.swing.*;

public class PlayerForm extends JFrame {
    private final MainForm mainForm;
    private final JTextField txtName;

    public PlayerForm(MainForm mainForm) {
        this.mainForm = mainForm;
        setTitle("Start");
        setSize(340, 160);
        setLocationRelativeTo(mainForm);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 20));
        centerPanel.add(new JLabel("Player name:"));
        txtName = new JTextField(15);
        centerPanel.add(txtName);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        JButton btnOk = new JButton("OK");
        JButton btnCancel = new JButton("Cancel");
        btnPanel.add(btnOk);
        btnPanel.add(btnCancel);

        add(centerPanel, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        btnOk.addActionListener(e -> okAction());
        btnCancel.addActionListener(e -> cancelAction());
    }

    public void okAction() {
        DiceGame.getInstance().start(txtName.getText());
        dispose();
        new RollForm(mainForm).setVisible(true);
    }

    public void cancelAction() {
        dispose();
        mainForm.setVisible(true);
    }
}