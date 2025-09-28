package Employee.dao.impl;

import Employee.dao.EmployeeDAO;
import Employee.model.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAOImpl implements EmployeeDAO {
    private final String DB_URL = "jdbc:mysql://10.116.64.14:13306/nhn_academy_41";
    private final String USER = "nhn_academy_41";
    private final String PASSWORD = "l8Oh!b594O5@o5pe";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, USER, PASSWORD);
    }

    /**
     * ResultSet에서 Employee 객체로 변환
     */
    private Employee mapResultSetToEmployee(ResultSet rs) throws SQLException {
        return new Employee(
                rs.getInt("employee_no"),
                rs.getString("employee_name"),
                rs.getInt("salary"),
                rs.getString("department_code")
        );
    }

    @Override
    public List<Employee> findAll() {
        List<Employee> employees = new ArrayList<>();
        String sql = "select employee_no, employee_no, employee_name, salary, department_code\n" +
                "    from Employees\n" +
                "order by  Employees.employee_no";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                employees.add(mapResultSetToEmployee(rs));
            }

        } catch (SQLException e) {
            System.err.println("전체 직원 조회 실패: " + e.getMessage());
            throw new RuntimeException("데이터베이스 조회 오류", e);
        }

        return employees;
    }

    @Override
    public Employee findById(int employeeNo) {
        String sql = "select employee_no, employee_name, salary, department_code\n" +
                "    from Employees\n" +
                "where employee_no = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, employeeNo);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToEmployee(rs);
            }

        } catch (SQLException e) {
            System.err.println("직원 조회 실패 (ID: " + employeeNo + "): " + e.getMessage());
            throw new RuntimeException("데이터베이스 조회 오류", e);
        }

        return null; // 해당 직원이 없음
    }

    @Override
    public int insert(Employee employee) {
        String sql = "INSERT INTO Employees (employee_no, employee_name, salary, department_code) VALUES (?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, employee.getEmployeeNo());
            pstmt.setString(2, employee.getEmployeeName());
            pstmt.setInt(3, employee.getSalary());
            pstmt.setString(4, employee.getDepartmentCode());

            return pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("직원 추가 실패: " + e.getMessage());

            // 중복 키 에러 처리
            if (e.getErrorCode() == 1062) { // MySQL 중복 키 에러 코드
                System.err.println("이미 존재하는 직원 번호입니다: " + employee.getEmployeeNo());
            }

            return 0;
        }
    }

    @Override
    public int update(Employee employee) {
        String sql = "UPDATE Employees SET employee_name = ?, department_code = ?, salary = ? WHERE employee_no = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, employee.getEmployeeName());
            pstmt.setString(2, employee.getDepartmentCode());
            pstmt.setInt(3, employee.getSalary());
            pstmt.setInt(4, employee.getEmployeeNo());

            return pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("직원 수정 실패: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int delete(int employeeNo) {
        String sql = "DELETE FROM Employees WHERE employee_no = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, employeeNo);

            return pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("직원 삭제 실패: " + e.getMessage());

            // 외래키 제약조건 에러 처리
            if (e.getErrorCode() == 1451) { // MySQL 외래키 제약조건 에러 코드
                System.err.println("다른 테이블에서 참조되고 있어 삭제할 수 없습니다.");
            }

            return 0;
        }
    }

    @Override
    public List<Employee> findByDepartment(String departmentCode) {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT employee_no, employee_name, salary, department_code FROM Employees WHERE department_code = ? ORDER BY employee_no";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, departmentCode);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                employees.add(mapResultSetToEmployee(rs));
            }

        } catch (SQLException e) {
            System.err.println("부서별 직원 조회 실패: " + e.getMessage());
            throw new RuntimeException("데이터베이스 조회 오류", e);
        }

        return employees;
    }

    @Override
    public List<Employee> findBySalaryRange(int minSalary, int maxSalary) {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT employee_no, employee_name, salary, department_code FROM Employees " +
                "WHERE salary BETWEEN ? AND ? ORDER BY salary DESC, employee_no";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, minSalary);
            pstmt.setInt(2, maxSalary);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                employees.add(mapResultSetToEmployee(rs));
            }

        } catch (SQLException e) {
            System.err.println("급여 범위 직원 조회 실패: " + e.getMessage());
            throw new RuntimeException("데이터베이스 조회 오류", e);
        }

        return employees;
    }
}
