package com.dooray.service;

import com.dooray.DatabaseConfig;

import java.sql.*;

public class AuthService {
    private final Connection conn;

    public AuthService() throws SQLException {
        this.conn = DatabaseConfig.getConnection();
    }

    public boolean loginUnsafe(String nickname) {
        try (Statement stmt = conn.createStatement()) {
            String sql = "SELECT * FROM Players WHERE nickname='" + nickname + "'";
            ResultSet rs = stmt.executeQuery(sql);
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean loginSafe(String nickname) {
        String sql = "SELECT * FROM Players WHERE nickname=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nickname);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
