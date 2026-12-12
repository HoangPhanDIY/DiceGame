package core;

import java.util.Observable;

@SuppressWarnings("deprecation")
public class Player extends Observable {
    public static final int MAX_TURNS = 10;
    private final String name;
    private int score = 0;
    private int turn = 0;

    public Player(String name) {
        this.name = (name == null || name.trim().isEmpty()) ? "Player" : name.trim();
        this.score = 0;
        this.turn = 0;
    }

    public void play(Die d1, Die d2) {
        if (isFinished()) {
            return;
        }
        turn++;
        d1.roll();
        d2.roll();
        if (d1.getFaceValue() + d2.getFaceValue() == 7) {
            score += 10;
        }
        setChanged();
        notifyObservers();
    }

    public boolean isFinished() {
        return turn >= MAX_TURNS;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public int getTurn() {
        return turn;
    }
}