package com.dooray.dao;


import com.dooray.dto.ActiveUserDto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class ActiveUserDao {
    private final Connection conn;

    public ActiveUserDao(Connection conn) {
        this.conn = conn;
    }


    public List<ActiveUserDto> getActiveUsers(Timestamp from, Timestamp to) throws SQLException {
        String sql = """
                SELECT p.player_id, p.nickname, COUNT(ph.play_history_id) AS total_games,
                MIN(ph.started_at) AS first_play, MAX(ph.ended_at) AS last_play
                FROM Players p
                JOIN PlayHistories ph ON p.player_id = ph.player_id
                WHERE ph.started_at BETWEEN ? AND ?
                GROUP BY p.player_id, p.nickname
                ORDER BY total_games DESC
                """;
        List<ActiveUserDto> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setTimestamp(1, from);
            ps.setTimestamp(2, to);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new ActiveUserDto(
                            rs.getInt("player_id"),
                            rs.getString("nickname"),
                            rs.getInt("total_games"),
                            rs.getTimestamp("first_play"),
                            rs.getTimestamp("last_play")
                    ));
                }
            }
        }
        return list;
    }
}