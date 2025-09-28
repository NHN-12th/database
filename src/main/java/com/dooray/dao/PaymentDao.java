package com.dooray.dao;

import com.dooray.dto.VipDto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentDao {
    private final Connection conn;

    public PaymentDao(Connection conn) {
        this.conn = conn;
    }


    private static final String INSERT_SQL =
            "INSERT INTO Payments (payment_id, player_id, amount, payment_method, paid_at, item_description) VALUES (?,?,?,?,?,?)";


    public int insert(Connection conn, int paymentId, int playerId, int amount, String method, Timestamp paidAt, String itemDesc) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {
            ps.setInt(1, paymentId);
            ps.setInt(2, playerId);
            ps.setInt(3, amount);
            ps.setString(4, method);
            ps.setTimestamp(5, paidAt);
            ps.setString(6, itemDesc);
            return ps.executeUpdate();
        }
    }


    public List<VipDto> getVipCustomers(int limit) throws SQLException {
        String sql = """
                SELECT p.player_id, p.nickname, SUM(pm.amount) AS total_amount, COUNT(*) AS cnt
                FROM Players p
                JOIN Payments pm ON p.player_id = pm.player_id
                GROUP BY p.player_id, p.nickname
                ORDER BY total_amount DESC
                LIMIT ?
                """;
        List<VipDto> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, limit);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new VipDto(rs.getInt("player_id"), rs.getString("nickname"), rs.getInt("total_amount"), rs.getInt("cnt")));
                }
            }
        }
        return list;
    }
}