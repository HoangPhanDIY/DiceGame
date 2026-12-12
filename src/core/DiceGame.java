package core;

import db.DBKit;
import db.HighScore;

public class DiceGame {
    private static DiceGame dg = null;
    private Player player;
    private Die d1;
    private Die d2;

    private DiceGame() {
        d1 = new Die();
        d2 = new Die();
    }

    public static synchronized DiceGame getInstance() {
        if (dg == null) {
            dg = new DiceGame();
        }
        return dg;
    }

    public void initDB(DBKit kit) {
        HighScore hs = kit.makeKit();
        HighScore.setInstance(hs);
        hs.load();
    }

    public void start(String playerName) {
        this.d1 = new Die();
        this.d2 = new Die();
        this.player = new Player(playerName);
    }

    public void rollDice() {
        if (player != null && !player.isFinished()) {
            player.play(d1, d2);
            if (player.isFinished()) {
                finishGame();
            }
        }
    }

    public void finishGame() {
        if (player != null && HighScore.getInstance() != null) {
            HighScore.getInstance().add(new Entry(player.getName(), player.getScore()));
            HighScore.getInstance().save();
        }
    }

    public Player getPlayer() {
        return player;
    }

    public Die getDie1() {
        return d1;
    }

    public Die getDie2() {
        return d2;
    }
}