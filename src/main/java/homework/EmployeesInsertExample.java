package homework;

import java.sql.*;

public class EmployeesInsertExample {
    public static final String DB_URL = "jdbc:mysql://10.116.64.14:13306/nhn_academy_41";
    public static final String USER = "nhn_academy_41";
    public static final String PASSWORD = "l8Oh!b594O5@o5pe";

    public void insertEmployee(int employeeNo, String employeeName, int salary, String departmentCode) {
        try (
                Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
                Statement stmt = conn.createStatement();
        ) {
            String sql = String.format("insert into Employees values(%d, '%s', %d, '%s')", employeeNo, employeeName, salary, departmentCode);

            int rowsAffected = stmt.executeUpdate(sql);
            if (rowsAffected > 0) {
                System.out.println("직원 추가 성공: " + employeeName);
            } else {
                System.out.println("직원 추가 실패");
            }

        } catch (SQLException e) {
            System.err.println("직원 추가 실패: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        EmployeesInsertExample example = new EmployeesInsertExample();


        // 테스트 데이터 삽입
        example.insertEmployee(2001, "김신입", 3500000, "D001");
        example.insertEmployee(2002, "박대리", 4500000, "D002");


        // 중복 삽입 테스트 (이미 존재하는 사번)
        example.insertEmployee(2001, "중복테스트", 4000000, "D003");
    }
}
