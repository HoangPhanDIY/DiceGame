package db;

import core.Entry;
import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HighScoreFile extends HighScore {
    private static final String FILE_NAME = "highscores.dat";

    @Override
    @SuppressWarnings("unchecked")
    public void load() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            entries = new ArrayList<>();
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            entries = (List<Entry>) ois.readObject();
            Collections.sort(entries);
        } catch (IOException | ClassNotFoundException e) {
            entries = new ArrayList<>();
        }
    }

    @Override
    public void save() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(entries);
        } catch (IOException e) {
            System.err.println("Lỗi lưu tệp HighScore: " + e.getMessage());
        }
    }
}