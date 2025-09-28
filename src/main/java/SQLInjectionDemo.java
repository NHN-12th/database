import java.sql.*;

public class SQLInjectionDemo {
    private static final String DB_URL = "jdbc:mysql://10.116.64.14:13306/nhn_academy_41";
    private static final String USER = "nhn_academy_41";
    private static final String PASSWORD = "l8Oh!b594O5@o5pe";

    // 취약한 검색 기능
    public void vulnerableSearch(String searchTerm) {
        String sql = "SELECT * FROM Employees WHERE employee_name LIKE '%" + searchTerm + "%'";

        System.out.println("실행될 SQL: " + sql);

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(rs.getString("employee_name"));
            }

        } catch (SQLException e) {
            System.err.println("검색 실패: " + e.getMessage());
        }
    }

    // 안전한 검색 기능
    public void safeSearch(String searchTerm) {
        String sql = "SELECT * FROM Employees WHERE employee_name LIKE ?";

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + searchTerm + "%");

            ResultSet rs = pstmt.executeQuery();

            System.out.println("=== 검색 결과 ===");
            while (rs.next()) {
                System.out.printf("%d번 %s - %s%n",
                        rs.getInt("employee_no"),
                        rs.getString("employee_name"),
                        rs.getString("department_code"));
            }

        } catch (SQLException e) {
            System.err.println("검색 실패: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SQLInjectionDemo sqlInjectionDemo = new SQLInjectionDemo();

        // 정상적인 검색
        System.out.println("=== 정상적인 검색 ===");
        sqlInjectionDemo.safeSearch("김");

        // 공격 시도 (안전한 버전에서는 단순히 문자열로 처리됨)
        System.out.println("\n=== 공격 시도 (안전한 버전) ===");
        sqlInjectionDemo.safeSearch("' OR '1'='1");

        // 공격 시도
        System.out.println("\n=== 공격 시도 (취약한 버전, 사용자 이름을 모르지만 모두 얻어내기) ===");
        sqlInjectionDemo.vulnerableSearch("' OR '1'='1");
    }
}