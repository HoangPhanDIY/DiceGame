package db;

public class JDBCKit extends DBKit {
    @Override
    public HighScore makeKit() {
        return new HighScoreJDBC();
    }
}