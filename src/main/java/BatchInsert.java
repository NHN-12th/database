import java.sql.*;

public class BatchInsert {
    // 데이터베이스 연결 정보
    private static final String DB_URL = "jdbc:mysql://localhost:3306/database_name?" +
            "useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Seoul&useSSL=false";
    private static final String USER = "root";
    private static final String PASSWORD = "your_password";

    public void batchInsertEmployees() {
        String sql = "INSERT INTO Employees (employee_no, employee_name, department_code, salary) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            conn.setAutoCommit(false);

            System.out.println("배치 작업을 시작합니다...");
            for (int i = 0; i < 1000; i++) {
                pstmt.setInt(1, 4001 + i);
                pstmt.setString(2, "영업직원" + (i + 1));
                pstmt.setString(3, "D002");
                pstmt.setInt(4, 3000000);

                pstmt.addBatch();
            }

            try {
                int[] results = pstmt.executeBatch();

                // 결과 확인
                int successCount = 0;
                for (int result : results) {
                    if (result >= 0) {
                        successCount++;
                    }
                }

                System.out.println("성공한 Insert: " + successCount + "건");
                conn.commit();

            } catch (BatchUpdateException e) {
                // Batch 실행 중 오류 발생
                System.err.println("Batch 실행 오류: " + e.getMessage());

                int[] updateCounts = e.getUpdateCounts();
                System.out.println("오류 발생 전까지 처리된 건수: " + updateCounts.length);

                conn.rollback();
            }

        } catch (SQLException e) {
            System.err.println("데이터베이스 오류: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        BatchInsert batchInsert = new BatchInsert();
        batchInsert.batchInsertEmployees();
    }
}