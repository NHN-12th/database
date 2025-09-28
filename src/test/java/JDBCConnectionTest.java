import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.sql.*;

public class JDBCConnectionTest {
    final String DB_URL = "jdbc:mysql://10.116.64.14:13306/nhn_academy_41";
    final String USER = "nhn_academy_41";
    final String PASSWORD = "l8Oh!b594O5@o5pe";

    @Test
    public void normalConnection() {
        try {
            String sql = "SELECT COUNT(*) FROM Employees";
            Connection connection = DriverManager.getConnection(DB_URL, USER, PASSWORD);
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            if (rs.next()) {
                Assertions.assertEquals(4, rs.getInt(1));
            }
        } catch (SQLException ignored) {
        }
    }

    @Test
    public void badConnection() {
        Assertions.assertAll(
                () -> Assertions.assertThrows(SQLException.class, () -> DriverManager.getConnection(DB_URL, "bad_user", PASSWORD)),
                () -> Assertions.assertThrows(SQLException.class, () -> DriverManager.getConnection(DB_URL, USER, "bad_password")),
                () -> Assertions.assertThrows(SQLException.class, () -> DriverManager.getConnection("bad_db", USER, PASSWORD))
        );
    }
}
