import java.sql.*;
import java.util.Scanner;

public class EmployeeManagementSystem {
    private static final String DB_URL = "jdbc:mysql://10.116.64.14:13306/nhn_academy_41";
    private static final String USER = "nhn_academy_41";
    private static final String PASSWORD = "l8Oh!b594O5@o5pe";

    public static void main(String[] args) {
        EmployeeManagementSystem ems = new EmployeeManagementSystem();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== 직원 관리 시스템 ===");
            System.out.println("1. 전체 직원 조회");
            System.out.println("2. 직원 추가");
            System.out.println("3. 급여 수정");
            System.out.println("4. 직원 삭제");
            System.out.println("5. 부서별 직원 조회");
            System.out.println("0. 종료");
            System.out.print("선택: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    ems.showAllEmployees();
                    break;
                case 2:
                    ems.addEmployee(scanner);
                    break;
                case 3:
                    ems.updateSalary(scanner);
                    break;
                case 4:
                    ems.deleteEmployee(scanner);
                    break;
                case 5:
                    ems.showEmployeesByDepartment(scanner);
                    break;
                case 0:
                    System.out.println("프로그램을 종료합니다.");
                    scanner.close();
                    return;
                default:
                    System.out.println("잘못된 선택입니다.");
            }
        }
    }

    // 이제 각 기능 별로 함수를 구현하세요.
    public void showAllEmployees() {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             Statement stmt = conn.createStatement()) {

            String sql = "select employee_no, employee_name, salary, D.department_code, D.department_name from Employees join nhn_academy_41.Departments D on D.department_code = Employees.department_code";
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("=== 직원 목록 ===");
            System.out.printf("%-6s %-10s %-10s %-6s %-6s%n", "사번", "이름", "급여", "부서", "부서 이름");
            System.out.println("-".repeat(50));


            while (rs.next()) {
                int empNo = rs.getInt("employee_no");
                String empName = rs.getString("employee_name");
                int salary = rs.getInt("salary");
                String deptCode = rs.getString("department_code");
                String deptName = rs.getString("department_name");

                System.out.printf("%-6d %-10s %-10d %-6s %-6s%n",
                        empNo, empName, salary, deptCode, deptName);
            }

        } catch (SQLException e) {
            System.err.println("직원 조회 실패: " + e.getMessage());
        }
    }

    public void addEmployee(Scanner scanner) {
        int newEmployeeNumber = scanner.nextInt();

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             Statement stmt = conn.createStatement()) {

            String sql1 = "select employee_no from Employees";
            ResultSet rs = stmt.executeQuery(sql1);

            while (rs.next()) {
                if (newEmployeeNumber == rs.getInt("employee_no")) {
                    throw new SQLException("중복된 직원 아이디");
                }
            }

            String empName = scanner.next();
            String deptCode = scanner.next();
            int salary = scanner.nextInt();

            String sql2 = String.format("insert into Employees values (%d, '%s', %d, '%s')", newEmployeeNumber, empName, salary, deptCode);
            int rowsAffected = stmt.executeUpdate(sql2);

            if (rowsAffected > 0) {
                System.out.println("직원 추가 성공: ");
            } else {
                System.out.println("직원 추가 실패");
            }

        } catch (SQLException e) {
            System.err.println("직원 추가 실패: " + e.getMessage());
        }
    }

    public void updateSalary(Scanner scanner) {
        int existEmployeeNumber = scanner.nextInt();

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             Statement stmt = conn.createStatement()) {

            String sql1 = "select employee_no from Employees";
            ResultSet rs = stmt.executeQuery(sql1);

            boolean isExistsEmployeeNumber = false;
            while (rs.next()) {
                if (existEmployeeNumber == rs.getInt("employee_no")) {
                    isExistsEmployeeNumber = true;
                    break;
                }
            }

            if (!isExistsEmployeeNumber) {
                throw new SQLException("존재하지 않는 직원 아이디");
            }

            int salary = scanner.nextInt();

            String sql2 = String.format("update Employees set salary = %d where employee_no = %d", salary, existEmployeeNumber);
            int rowsAffected = stmt.executeUpdate(sql2);

            if (rowsAffected > 0) {
                System.out.println("급여 업데이트 성공: " + existEmployeeNumber + "번 직원");
            } else {
                System.out.println("직원 수정 실패");
            }

        } catch (SQLException e) {
            System.err.println("직원 수정 실패: " + e.getMessage());
        }
    }

    public void deleteEmployee(Scanner scanner) {
        int existEmployeeNumber = scanner.nextInt();

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             Statement stmt = conn.createStatement()) {

            String sql = String.format("delete from Employees where employee_no = %d", existEmployeeNumber);
            int rowsAffected = stmt.executeUpdate(sql);

            if (rowsAffected > 0) {
                System.out.println("직원 삭제 성공: " + existEmployeeNumber + "번 직원");
            } else {
                System.out.println("해당 직원을 찾을 수 없습니다: " + existEmployeeNumber);
            }

        } catch (SQLException e) {
            System.err.println("직원 삭제 실패: " + e.getMessage());
        }
    }

    public void showEmployeesByDepartment(Scanner scanner) {
        String departmentCode = scanner.next();
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             Statement stmt = conn.createStatement()) {

            String sql = String.format("select employee_no, employee_name, salary from Employees where department_code = '%s' order by salary desc", departmentCode);
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("=== 직원 목록 ===");
            System.out.printf("%-6s %-10s %-10s%n", "사번", "이름", "급여");
            System.out.println("-".repeat(50));


            while (rs.next()) {
                int empNo = rs.getInt("employee_no");
                String empName = rs.getString("employee_name");
                int salary = rs.getInt("salary");

                System.out.printf("%-6d %-10s %-10d%n",
                        empNo, empName, salary);
            }

        } catch (SQLException e) {
            System.err.println("직원 조회 실패: " + e.getMessage());
        }
    }
}