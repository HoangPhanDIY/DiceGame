package db;

public class FileKit extends DBKit {
    @Override
    public HighScore makeKit() {
        return new HighScoreFile();
    }
}