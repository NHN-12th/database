package com.dooray.dao;

import java.sql.*;

public class ScoreDao {
    private static final String INSERT_SQL =
            "INSERT INTO Scores (score_id, play_history_id, score, result) VALUES (?,?,?,?)";

    public int insert(Connection conn, int scoreId, int playHistoryId, int score, String result) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {
            ps.setInt(1, scoreId);
            ps.setInt(2, playHistoryId);
            ps.setInt(3, score);
            ps.setString(4, result);
            return ps.executeUpdate();
        }
    }
}