package homework;

import java.sql.*;

public class EmployeesSelectExample {
    public static final String DB_URL = "jdbc:mysql://10.116.64.14:13306/nhn_academy_41";
    public static final String USER = "nhn_academy_41";
    public static final String PASSWORD = "l8Oh!b594O5@o5pe";

    public void selectAllEmployees() {
        String sql = "select * from Employees";

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("=== Employees 테이블 전체 조회 ===");
            System.out.printf("%-6s %-10s %-10s %-6s%n", "사번", "이름", "급여", "부서코드");
            System.out.println("-".repeat(40));

            int count = 0;
            while (rs.next()) {
                int empNo = rs.getInt("employee_no");
                String empName = rs.getString("employee_name");
                int salary = rs.getInt("salary");
                String deptCode = rs.getString("department_code");

                System.out.printf("%-6d %-10s %-10d %-6s%n",
                        empNo, empName, salary, deptCode);
                count++;
            }

            System.out.println("총 " + count + "명의 직원이 조회되었습니다.");


        } catch (SQLException e) {
            System.err.println("직원 조회 실패: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        EmployeesSelectExample employeesSelectExample = new EmployeesSelectExample();
        employeesSelectExample.selectAllEmployees();
    }
}