import java.sql.*;

public class TransactionExample {
    private static final String DB_URL = "jdbc:mysql://10.116.64.14:13306/nhn_academy_41?" +
            "useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Seoul&useSSL=false";
    private static final String USER = "nhn_academy_41";
    private static final String PASSWORD = "l8Oh!b594O5@o5pe";

    public void increaseSalaryForTwoEmployees() {
        // try-with-resources를 사용하여 자동 리소스 해제
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD)) {

            // 트랜잭션 시작
            conn.setAutoCommit(false);

            System.out.println("=== 트랜잭션 시작 ===");
            System.out.println("-- 1. 개발팀으로 이동할 직원들 급여 조정 (개발팀 수준으로)");

            // 1. 1001번 직원 급여 10만원 인상
            try (PreparedStatement pstmt1 = conn.prepareStatement(
                    "UPDATE Employees SET salary = salary + 100000 WHERE employee_no = 1001")) {
                int result1 = pstmt1.executeUpdate();
                System.out.println("1001번 직원 급여 인상: " + (result1 > 0 ? "성공" : "실패"));
            }

            // 2. 1002번 직원 급여 10만원 인상
            try (PreparedStatement pstmt2 = conn.prepareStatement(
                    "UPDATE Employees SET salary = salary + 100000 WHERE employee_no = 1002")) {
                int result2 = pstmt2.executeUpdate();
                System.out.println("1002번 직원 급여 인상: " + (result2 > 0 ? "성공" : "실패"));
            }

            // 모든 작업이 성공했을 때 변경사항 저장
            conn.commit();
            System.out.println("=== 트랜잭션 커밋 완료 ===");
            System.out.println("두 직원의 급여 인상이 성공적으로 완료되었습니다.");

        } catch (SQLException e) {
            System.err.println("트랜잭션 실패: " + e.getMessage());
            System.err.println("모든 변경사항이 롤백되었습니다.");
        }
    }

    public static void main(String[] args) {
        TransactionExample example = new TransactionExample();
        example.increaseSalaryForTwoEmployees();
    }
}