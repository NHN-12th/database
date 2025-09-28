package homework;

import java.sql.*;

public class ResourceManagementExample {
    public static final String DB_URL = "jdbc:mysql://10.116.64.14:13306/nhn_academy_41";
    public static final String USER = "nhn_academy_41";
    public static final String PASSWORD = "l8Oh!b594O5@o5pe";

    public void tryWithResourcesWay() {
        String sql = "SELECT employee_no, employee_name, salary, department_code FROM Employees";

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("=== Employees 정보 조회 ===");

            while (rs.next()) {
                int empNo = rs.getInt("employee_no");
                String empName = rs.getString("employee_name");
                int salary = rs.getInt("salary");
                String deptCode = rs.getString("department_code");

                System.out.printf("%d: %s (%s원) - %s%n",
                        empNo, empName, String.format("%,d", salary), deptCode);
            }

            System.out.println("자동으로 모든 리소스가 해제되었습니다.");

        } catch (SQLException e) {
            System.err.println("직원 조회 실패: " + e.getMessage());
        }
    }


    public static void main(String[] args) {
        ResourceManagementExample example = new ResourceManagementExample();

        System.out.println("try-with-resources 방식:");
        example.tryWithResourcesWay();
    }
}