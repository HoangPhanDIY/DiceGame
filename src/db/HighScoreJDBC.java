package db;

import core.Entry;
import java.sql.*;
import java.util.ArrayList;

public class HighScoreJDBC extends HighScore {
    private final String url = "jdbc:mysql://localhost:3306/dicegame";
    private final String user = "root";
    private final String password = "";

    @Override
    public void load() {
        entries = new ArrayList<>();
        String sql = "SELECT player_name, score FROM high_scores ORDER BY score DESC";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                entries.add(new Entry(rs.getString("player_name"), rs.getInt("score")));
            }
        } catch (SQLException e) {
            System.err.println("Không kết nối được CSDL JDBC: " + e.getMessage());
        }
    }

    @Override
    public void save() {
        String deleteSql = "DELETE FROM high_scores";
        String insertSql = "INSERT INTO high_scores (player_name, score) VALUES (?, ?)";
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            try (Statement delStmt = conn.createStatement()) {
                delStmt.executeUpdate(deleteSql);
            }
            try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
                for (Entry entry : entries) {
                    pstmt.setString(1, entry.getName());
                    pstmt.setInt(2, entry.getScore());
                    pstmt.addBatch();
                }
                pstmt.executeBatch();
            }
        } catch (SQLException e) {
            System.err.println("Lỗi ghi CSDL JDBC: " + e.getMessage());
        }
    }
}