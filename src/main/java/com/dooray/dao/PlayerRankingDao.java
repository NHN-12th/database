package com.dooray.dao;


import com.dooray.dto.PlayerRankingDto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class PlayerRankingDao {
    private final Connection conn;


    public PlayerRankingDao(Connection conn) {
        this.conn = conn;
    }


    public List<PlayerRankingDto> getPlayerRankings() throws SQLException {
        String sql = """
                SELECT p.player_id, p.nickname,
                MAX(s.score) AS max_score,
                AVG(s.score) AS avg_score
                FROM Players p
                JOIN PlayHistories ph ON p.player_id = ph.player_id
                JOIN Scores s ON ph.play_history_id = s.play_history_id
                GROUP BY p.player_id, p.nickname
                ORDER BY avg_score DESC;
                """;
        List<PlayerRankingDto> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new PlayerRankingDto(
                        rs.getInt("player_id"),
                        rs.getString("nickname"),
                        rs.getInt("max_score"),
                        rs.getDouble("avg_score")
                ));
            }
        }
        return list;
    }
}