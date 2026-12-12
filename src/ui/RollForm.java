package ui;

import core.DiceGame;
import core.Player;
import java.awt.*;
import javax.swing.*;

public class RollForm extends JFrame {
    private final MainForm mainForm;
    private final JButton btnRoll;

    public RollForm(MainForm mainForm) {
        this.mainForm = mainForm;
        DiceGame game = DiceGame.getInstance();
        Player player = game.getPlayer();

        setTitle("Dice Game - " + player.getName());
        setSize(380, 220);
        setLocationRelativeTo(mainForm);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        PlayerView playerView = new PlayerView(player);
        add(playerView, BorderLayout.NORTH);

        JPanel dicePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 25));
        dicePanel.add(new DieView("Die 1", game.getDie1()));
        dicePanel.add(new DieView("Die 2", game.getDie2()));
        add(dicePanel, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 12));
        btnRoll = new JButton("Roll");
        JButton btnCancel = new JButton("Cancel");
        btnPanel.add(btnRoll);
        btnPanel.add(btnCancel);
        add(btnPanel, BorderLayout.SOUTH);

        btnRoll.addActionListener(e -> rollAction());
        btnCancel.addActionListener(e -> cancelAction());
    }

    public void rollAction() {
        DiceGame game = DiceGame.getInstance();
        game.rollDice();
        Player p = game.getPlayer();
        if (p.isFinished()) {
            btnRoll.setEnabled(false);
            JOptionPane.showMessageDialog(
                this,
                "Hoàn thành 10 lượt chơi!\nNgười chơi: " + p.getName() + "\nTổng điểm: " + p.getScore(),
                "Kết thúc ván chơi",
                JOptionPane.INFORMATION_MESSAGE
            );
            dispose();
            mainForm.setVisible(true);
        }
    }

    public void cancelAction() {
        dispose();
        mainForm.setVisible(true);
    }
}