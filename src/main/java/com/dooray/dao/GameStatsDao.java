package com.dooray.dao;

import com.dooray.dto.GameStatsDto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class GameStatsDao {
    private final Connection conn;

    public GameStatsDao(Connection conn) {
        this.conn = conn;
    }

    public List<GameStatsDto> getGameStats() throws SQLException {
        String sql = """
                SELECT g.game_id, g.title,
                AVG(s.score) AS avg_score,
                MAX(s.score) AS max_score
                FROM Games g
                JOIN PlayHistories ph ON g.game_id = ph.game_id
                JOIN Scores s ON ph.play_history_id = s.play_history_id
                GROUP BY g.game_id, g.title
                ORDER BY avg_score ASC;
                """;
        List<GameStatsDto> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new GameStatsDto(
                        rs.getInt("game_id"),
                        rs.getString("title"),
                        rs.getDouble("avg_score"),
                        rs.getInt("max_score")
                ));
            }
        }
        return list;
    }
}