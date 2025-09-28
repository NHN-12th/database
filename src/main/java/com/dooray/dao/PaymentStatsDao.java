package com.dooray.dao;

import com.dooray.dto.PaymentStatsDto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PaymentStatsDao {
    private final Connection conn;

    public PaymentStatsDao(Connection conn) {
        this.conn = conn;
    }


    public List<PaymentStatsDto> getPaymentStats() throws SQLException {
        String sql = """
                SELECT payment_method, COUNT(*) AS count, SUM(amount) AS total_amount, AVG(amount) AS avg_amount
                FROM Payments
                GROUP BY payment_method
                """;
        List<PaymentStatsDto> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new PaymentStatsDto(
                        rs.getString("payment_method"),
                        rs.getInt("count"),
                        rs.getInt("total_amount"),
                        rs.getInt("avg_amount")
                ));
            }
        }
        return list;
    }
}