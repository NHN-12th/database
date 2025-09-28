import java.sql.*;

public class StatementExample {
    //SELECT
    public void selectEmployees() {
        try (Connection conn = DriverManager.getConnection(ConnectionManager.DB_URL, ConnectionManager.USER, ConnectionManager.PASSWORD);
             Statement stmt = conn.createStatement()) {

            String sql = "SELECT employee_no, employee_name, salary, department_code from Employees";
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("=== 직원 목록 ===");
            System.out.printf("%-6s %-10s %-10s %-6s%n", "사번", "이름", "급여", "부서");
            System.out.println("-".repeat(40));


            while (rs.next()) {
                int empNo = rs.getInt("employee_no");
                String empName = rs.getString("employee_name");
                int salary = rs.getInt("salary");
                String deptCode = rs.getString("department_code");

                System.out.printf("%-6d %-10s %-10d %-6s%n",
                        empNo, empName, salary, deptCode);
            }

        } catch (SQLException e) {
            System.err.println("직원 조회 실패: " + e.getMessage());
        }
    }

    public void insertEmployee(int empNo, String empName, String deptCode, int salary) {
        try (Connection conn = DriverManager.getConnection(ConnectionManager.DB_URL, ConnectionManager.USER, ConnectionManager.PASSWORD);
             Statement stmt = conn.createStatement()) {

            String sql = String.format("insert into Employees values (%d, '%s', %d, '%s')", empNo, empName, salary, deptCode);
            int rowsAffected = stmt.executeUpdate(sql);

            if (rowsAffected > 0) {
                System.out.println("직원 추가 성공: " + empName);
            } else {
                System.out.println("직원 추가 실패");
            }

        } catch (SQLException e) {
            System.err.println("직원 추가 실패: " + e.getMessage());
        }
    }

    public void updateEmployeeSalary(int empNo, int newSalary) {
        try (Connection conn = DriverManager.getConnection(ConnectionManager.DB_URL, ConnectionManager.USER, ConnectionManager.PASSWORD);
             Statement stmt = conn.createStatement()) {

            String sql = String.format("update Employees set salary = %d where employee_no = %d", newSalary, empNo);
            int rowsAffected = stmt.executeUpdate(sql);

            if (rowsAffected > 0) {
                System.out.println("급여 업데이트 성공: " + empNo + "번 직원");
            } else {
                System.out.println("해당 직원을 찾을 수 없습니다: " + empNo);
            }

        } catch (SQLException e) {
            System.err.println("급여 업데이트 실패: " + e.getMessage());
        }
    }

    public void deleteEmployee(int empNo) {
        try (Connection conn = DriverManager.getConnection(ConnectionManager.DB_URL, ConnectionManager.USER, ConnectionManager.PASSWORD);
             Statement stmt = conn.createStatement()) {

            String sql = String.format("delete from Employees where employee_no = %d", empNo);
            int rowsAffected = stmt.executeUpdate(sql);

            if (rowsAffected > 0) {
                System.out.println("직원 삭제 성공: " + empNo + "번 직원");
            } else {
                System.out.println("해당 직원을 찾을 수 없습니다: " + empNo);
            }

        } catch (SQLException e) {
            System.err.println("직원 삭제 실패: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        StatementExample statementExample = new StatementExample();
//        statementExample.selectEmployees();

//        statementExample.insertEmployee(1005, "최인턴", "D001", 2000000);
//        statementExample.selectEmployees();

//        statementExample.updateEmployeeSalary(1005, 2500000);
//        statementExample.selectEmployees();

        statementExample.deleteEmployee(1005);
        statementExample.selectEmployees();
    }
}
