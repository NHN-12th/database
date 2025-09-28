package com.dooray.dao;

import java.sql.*;

public class PlayHistoryDao {
    private static final String INSERT_SQL =
            "INSERT INTO PlayHistories (play_history_id, player_id, game_id, started_at, ended_at) VALUES (?,?,?,?,?)";
    
    public int insert(Connection conn, int playHistoryId, int playerId, int gameId, Timestamp startedAt, Timestamp endedAt) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {
            ps.setInt(1, playHistoryId);
            ps.setInt(2, playerId);
            ps.setInt(3, gameId);
            ps.setTimestamp(4, startedAt);
            ps.setTimestamp(5, endedAt);
            return ps.executeUpdate();
        }
    }
}
