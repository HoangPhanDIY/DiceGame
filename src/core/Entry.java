package core;

import java.io.Serializable;

public class Entry implements Serializable, Comparable<Entry> {
    private static final long serialVersionUID = 1L;
    private final String name;
    private final int score;

    public Entry(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    @Override
    public int compareTo(Entry other) {
        return Integer.compare(other.score, this.score); // Sắp xếp điểm giảm dần
    }
}