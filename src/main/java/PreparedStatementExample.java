import java.sql.*;

public class PreparedStatementExample {
    private static final String DB_URL = "jdbc:mysql://10.116.64.14:13306/nhn_academy_41";
    private static final String USER = "nhn_academy_41";
    private static final String PASSWORD = "l8Oh!b594O5@o5pe";

    // 부서별 직원 조회
    public void getEmployeesByDepartment(String deptCode) {
        String sql = "SELECT employee_no, employee_name, salary " +
                "FROM Employees WHERE department_code = ? ORDER BY salary DESC";

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // 파라미터 설정
            pstmt.setString(1, deptCode);

            // 쿼리 실행
            ResultSet rs = pstmt.executeQuery();

            System.out.println("=== " + deptCode + " 부서 직원 목록 ===");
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

    // 급여 범위로 직원 검색
    public void getEmployeesBySalaryRange(int minSalary, int maxSalary) {
        String sql = "SELECT employee_no, employee_name, salary, department_code " +
                "FROM Employees WHERE salary BETWEEN ? AND ? ORDER BY salary";

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, minSalary);
            pstmt.setInt(2, maxSalary);

            ResultSet rs = pstmt.executeQuery();

            System.out.printf("=== 급여 %,d원 ~ %,d원 직원 목록 ===%n", minSalary, maxSalary);
            while (rs.next()) {
                System.out.printf("%d번 %s - %,d원 (%s)%n",
                        rs.getInt("employee_no"),
                        rs.getString("employee_name"),
                        rs.getInt("salary"),
                        rs.getString("department_code"));
            }

        } catch (SQLException e) {
            System.err.println("급여 범위 검색 실패: " + e.getMessage());
        }
    }

    public boolean insertEmployee(int employeeNo, String employeeName, String departmentCode, int salary) {
        String sql = "INSERT INTO Employees (employee_no, employee_name, department_code, salary) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // 파라미터 설정
            pstmt.setInt(1, employeeNo);
            pstmt.setString(2, employeeName);
            pstmt.setString(3, departmentCode);
            pstmt.setInt(4, salary);

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("직원 추가 성공: " + employeeName);
                return true;
            } else {
                System.out.println("직원 추가 실패");
                return false;
            }

        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                System.err.println("이미 존재하는 사번입니다: " + employeeName);
            } else {
                System.err.println("직원 추가 실패: " + e.getMessage());
            }
            return false;
        }
    }

    public boolean updateEmployeeSalary(int empNo, int newSalary) {
        String sql = "UPDATE Employees SET salary = ? WHERE employee_no = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, newSalary);
            pstmt.setInt(2, empNo);

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("급여 업데이트 성공: " + empNo + "번 직원");
                return true;
            } else {
                System.out.println("해당 직원을 찾을 수 없습니다: " + empNo);
                return false;
            }

        } catch (SQLException e) {
            System.err.println("급여 업데이트 실패: " + e.getMessage());
            return false;
        }
    }

    // 부서별 급여 인상
    public void increaseSalaryByDepartment(String deptCode, double increaseRate) {
        String sql = "UPDATE Employees SET salary = salary * ? WHERE department_code = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDouble(1, 1 + increaseRate);  // 1.1 = 10% 인상
            pstmt.setString(2, deptCode);

            int rowsAffected = pstmt.executeUpdate();

            System.out.printf("%s 부서 %d명의 급여가 %.1f%% 인상되었습니다.%n",
                    deptCode, rowsAffected, increaseRate * 100);

        } catch (SQLException e) {
            System.err.println("부서별 급여 인상 실패: " + e.getMessage());
        }
    }

    public boolean deleteEmployee(int empNo) {
        // 삭제 전 직원 정보 조회
        String selectSql = "SELECT employee_name FROM Employees WHERE employee_no = ?";
        String deleteSql = "DELETE FROM Employees WHERE employee_no = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             PreparedStatement selectStmt = conn.prepareStatement(selectSql);
             PreparedStatement deleteStmt = conn.prepareStatement(deleteSql)) {

            // 직원 존재 확인
            selectStmt.setInt(1, empNo);
            ResultSet rs = selectStmt.executeQuery();

            if (!rs.next()) {
                System.out.println("해당 직원을 찾을 수 없습니다: " + empNo);
                return false;
            }

            String empName = rs.getString("employee_name");

            // 삭제 실행
            deleteStmt.setInt(1, empNo);
            int rowsAffected = deleteStmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("직원 삭제 성공: " + empName);
                return true;
            } else {
                System.out.println("직원 삭제 실패");
                return false;
            }

        } catch (SQLException e) {
            System.err.println("직원 삭제 실패: " + e.getMessage());
            return false;
        }
    }

    public static void main(String[] args) {
        PreparedStatementExample preparedStatementExample = new PreparedStatementExample();
//        preparedStatementExample.getEmployeesByDepartment("D001");
//        preparedStatementExample.getEmployeesBySalaryRange(0, 4000000);

//        preparedStatementExample.insertEmployee(1005, "최인턴", "D001", 2000000);

//        preparedStatementExample.updateEmployeeSalary(1005, 2500000);
//        preparedStatementExample.increaseSalaryByDepartment("D003", 0.1);

//        preparedStatementExample.deleteEmployee(1005);
    }
}