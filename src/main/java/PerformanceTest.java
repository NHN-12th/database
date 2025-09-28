import java.sql.*;

public class PerformanceTest {
    private static final String DB_URL = "jdbc:mysql://10.116.64.14:13306/nhn_academy_41?" +
            "useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Seoul&useSSL=false";
    private static final String USER = "nhn_academy_41";
    private static final String PASSWORD = "l8Oh!b594O5@o5pe";

    public static void main(String[] args) {
        // 성능 테스트 실행
        testInsert1000();
        testSelect1000();
        testDelete1000();
    }

    /**
     * 1000개 INSERT 성능 테스트 (사번 5001~6000)
     */
    public static void testInsert1000() {
        StopWatch sw = new StopWatch("1000명 직원 추가");
        sw.start();

        String sql = "INSERT INTO Employees (employee_no, employee_name, department_code, salary) VALUES (?, ?, ?, ?)";
        int successCount = 0;

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            for (int i = 5001; i <= 6000; i++) {
                pstmt.setInt(1, i);
                pstmt.setString(2, "성능테스트직원" + i);
                pstmt.setString(3, "D00" + ((i % 4) + 1)); // D001~D004 순환
                pstmt.setInt(4, 3000000 + ((i % 10) * 100000)); // 300만~390만

                int result = pstmt.executeUpdate();
                if (result > 0) {
                    successCount++;
                }
            }

        } catch (SQLException e) {
            System.err.println("INSERT 실행 실패: " + e.getMessage());
        }

        sw.stop();
        System.out.println("성공적으로 추가된 직원 수: " + successCount + "명\n");
    }

    /**
     * 1000개 SELECT 성능 테스트 (사번 5001~6000 개별 조회)
     */
    public static void testSelect1000() {
        StopWatch sw = new StopWatch("1000명 개별 조회");
        sw.start();

        String sql = "SELECT employee_no, employee_name, department_code, salary FROM Employees WHERE employee_no = ?";
        int foundCount = 0;

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            for (int i = 5001; i <= 6000; i++) {
                pstmt.setInt(1, i);

                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        foundCount++;
                        // 데이터 읽기 시뮬레이션
                        String name = rs.getString("employee_name");
                        String dept = rs.getString("department_code");
                        int salary = rs.getInt("salary");
                    }
                }
            }

        } catch (SQLException e) {
            System.err.println("SELECT 실행 실패: " + e.getMessage());
        }

        sw.stop();
        System.out.println("조회된 직원 수: " + foundCount + "명\n");
    }

    /**
     * 1000개 DELETE 성능 테스트 (사번 5001~6000 삭제)
     */
    public static void testDelete1000() {
        StopWatch sw = new StopWatch("1000명 직원 삭제");
        sw.start();

        String sql = "DELETE FROM Employees WHERE employee_no = ?";
        int deletedCount = 0;

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            for (int i = 5001; i <= 6000; i++) {
                pstmt.setInt(1, i);

                int result = pstmt.executeUpdate();
                if (result > 0) {
                    deletedCount++;
                }
            }

        } catch (SQLException e) {
            System.err.println("DELETE 실행 실패: " + e.getMessage());
        }

        sw.stop();
        System.out.println("삭제된 직원 수: " + deletedCount + "명\n");
    }
}