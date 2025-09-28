package com.dooray;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {
    private static final String INNER_DB_URL = "jdbc:mysql://10.116.64.14:13306/nhn_academy_41";
    private static final String OUTER_DB_URL = "jdbc:mysql://220.67.216.14:13306/nhn_academy_41";
    private static final String USER = "nhn_academy_41";
    private static final String PASSWORD = "l8Oh!b594O5@o5pe";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(OUTER_DB_URL, USER, PASSWORD);
    }
}
