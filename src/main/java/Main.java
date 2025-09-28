import java.sql.*;

public class Main {
    public static void main(String[] args) throws SQLException {
//        System.out.println("Hello world");
//
//        Connection connection = ConnectionManager.getConnection();
//
//        ConnectionManager.closeConnection(connection);
//
//        Main main = new Main();
//        main.demonstrateAutoClose();

        Connection connection = ConnectionPoolManager.getConnection();
        System.out.println("Connection is connect");
    }

    public void demonstrateAutoClose() {
        String sql = "SELECT COUNT(*) FROM Employees";

        try (Connection conn = DriverManager.getConnection(ConnectionManager.DB_URL, ConnectionManager.USER, ConnectionManager.PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                System.out.println("Total employees: " + rs.getInt(1));
            }
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        }
    }
}
