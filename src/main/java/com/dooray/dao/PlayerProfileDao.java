package com.dooray.dao;


import com.dooray.RecentPlayDto;
import com.dooray.dto.PlayerProfileDto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class PlayerProfileDao {
    private final Connection conn;

    public PlayerProfileDao(Connection conn) {
        this.conn = conn;
    }


    public PlayerProfileDto getPlayerProfile(int playerId) throws SQLException {
        String sql = "SELECT player_id, nickname, email, country, joined_at FROM Players WHERE player_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, playerId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new PlayerProfileDto(
                            rs.getInt("player_id"),
                            rs.getString("nickname"),
                            rs.getString("email"),
                            rs.getString("country"),
                            rs.getTimestamp("joined_at")
                    );
                }
            }
        }
        return null;
    }


    public List<RecentPlayDto> getRecentPlays(int playerId, int limit) throws SQLException {
        String sql = """
                SELECT ph.play_history_id, g.title AS game_title, ph.started_at, ph.ended_at,
                TIMESTAMPDIFF(SECOND, ph.started_at, ph.ended_at) AS play_seconds,
                s.score, s.result
                FROM PlayHistories ph
                JOIN Games g ON ph.game_id = g.game_id
                LEFT JOIN Scores s ON ph.play_history_id = s.play_history_id
                WHERE ph.player_id = ?
                ORDER BY ph.started_at DESC
                LIMIT ?
                """;
        List<RecentPlayDto> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, playerId);
            ps.setInt(2, limit);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new RecentPlayDto(
                            rs.getInt("play_history_id"),
                            rs.getString("game_title"),
                            rs.getTimestamp("started_at"),
                            rs.getTimestamp("ended_at"),
                            rs.getLong("play_seconds"),
                            rs.getInt("score"),
                            rs.getString("result")
                    ));
                }
            }
        }
        return list;
    }
}