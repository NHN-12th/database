import java.sql.*;

public class SecureEmployeeSearch {
    private static final String DB_URL = "jdbc:mysql://10.116.64.14:13306/nhn_academy_41";
    private static final String USER = "nhn_academy_41";
    private static final String PASSWORD = "l8Oh!b594O5@o5pe";

    public void findById(int empNo) {
        String sql = "select employee_no, employee_name, salary from Employees where employee_no = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // 파라미터 설정
            pstmt.setString(1, String.valueOf(empNo));

            // 쿼리 실행
            ResultSet rs = pstmt.executeQuery();

            System.out.println("=== " + empNo + "번 직원 ===");
            while (rs.next()) {
                System.out.printf("%d번 %s - %,d원%n",
                        rs.getInt("employee_no"),
                        rs.getString("employee_name"),
                        rs.getInt("salary"));
            }

        } catch (SQLException e) {
            System.err.println("직원 조회 실패: " + e.getMessage());
        }
    }

    public void findByName(String empName) {
        String sql = "select employee_no, employee_name, salary from Employees where employee_name = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // 파라미터 설정
            pstmt.setString(1, empName);

            // 쿼리 실행
            ResultSet rs = pstmt.executeQuery();

            System.out.println("=== 이름이 " + empName + "인 직원 ===");
            while (rs.next()) {
                System.out.printf("%d번 %s - %,d원%n",
                        rs.getInt("employee_no"),
                        rs.getString("employee_name"),
                        rs.getInt("salary"));
            }

        } catch (SQLException e) {
            System.err.println("직원 조회 실패: " + e.getMessage());
        }
    }

    public void findByDepartment(String deptName) {

        String sql = "select employee_no, employee_name, salary from Employees join nhn_academy_41.Departments D on D.department_code = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // 파라미터 설정
            pstmt.setString(1, deptName);

            // 쿼리 실행
            ResultSet rs = pstmt.executeQuery();

            System.out.println("=== 부서가 " + deptName + "인 직원 ===");
            while (rs.next()) {
                System.out.printf("%d번 %s - %,d원%n",
                        rs.getInt("employee_no"),
                        rs.getString("employee_name"),
                        rs.getInt("salary"));
            }

        } catch (SQLException e) {
            System.err.println("직원 조회 실패: " + e.getMessage());
        }
    }

    public void findBySalaryRange(int startSalary, int endRange) {
    }

    public static void main(String[] args) {
        SecureEmployeeSearch secureEmployeeSearch = new SecureEmployeeSearch();
        secureEmployeeSearch.findById(1001);
        secureEmployeeSearch.findByName("김철수");
        secureEmployeeSearch.findByDepartment("D001");
    }
}
