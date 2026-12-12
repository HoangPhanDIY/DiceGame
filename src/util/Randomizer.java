package util;

import java.util.Random;

public class Randomizer {
    private static Randomizer instance = null;
    private final Random random;

    private Randomizer() {
        random = new Random();
    }

    public static synchronized Randomizer getInstance() {
        if (instance == null) {
            instance = new Randomizer();
        }
        return instance;
    }

    public int getValue() {
        return random.nextInt(6) + 1;
    }
}