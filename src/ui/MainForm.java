package ui;

import java.awt.*;
import javax.swing.*;

public class MainForm extends JFrame {
    public MainForm() {
        setTitle("Dice Game");
        setSize(380, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lblTitle = new JLabel("Dice Game", SwingConstants.CENTER);
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitle.setForeground(new Color(40, 90, 170));
        add(lblTitle, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 20));
        JButton btnPlay = new JButton("Play");
        JButton btnHighScore = new JButton("View High Score");
        JButton btnExit = new JButton("Exit");

        btnPanel.add(btnPlay);
        btnPanel.add(btnHighScore);
        btnPanel.add(btnExit);
        add(btnPanel, BorderLayout.SOUTH);

        btnPlay.addActionListener(e -> startAction());
        btnHighScore.addActionListener(e -> hscoreAction());
        btnExit.addActionListener(e -> exitAction());
    }

    public void startAction() {
        setVisible(false);
        new PlayerForm(this).setVisible(true);
    }

    public void hscoreAction() {
        setVisible(false);
        new HighScoreForm(this).setVisible(true);
    }

    public void exitAction() {
        System.exit(0);
    }
}