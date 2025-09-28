package Employee.service;

import Employee.dao.EmployeeDAO;
import Employee.dao.impl.EmployeeDAOImpl;
import Employee.model.Employee;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/**
 * 직원 관련 비즈니스 로직을 담당하는 서비스 클래스
 */
public class EmployeeService {
    private EmployeeDAO employeeDAO;

    public EmployeeService() {
        this.employeeDAO = new EmployeeDAOImpl();
    }

    /**
     * 직원 승진 처리 (급여 인상)
     */
    public boolean promoteEmployee(int employeeNo, int salaryIncrease) {
        try {
            Employee employee = employeeDAO.findById(employeeNo);
            if (employee == null) {
                System.out.println("직원을 찾을 수 없습니다: " + employeeNo);
                return false;
            }

            int newSalary = employee.getSalary() + salaryIncrease;
            employee.setSalary(newSalary);

            int result = employeeDAO.update(employee);
            if (result > 0) {
                System.out.println(employee.getEmployeeName() + " 직원이 승진했습니다!");
                System.out.println("이전 급여: " + String.format("%,d원", (newSalary - salaryIncrease)));
                System.out.println("현재 급여: " + String.format("%,d원", newSalary));
                return true;
            }

            return false;

        } catch (Exception e) {
            System.err.println("승진 처리 실패: " + e.getMessage());
            return false;
        }
    }

    /**
     * 직원 부서 이동
     */
    public boolean transferEmployee(int employeeNo, String newDepartmentCode, String reason) {
        try {
            // 1. 직원 존재 확인
            Employee employee = employeeDAO.findById(employeeNo);
            if (employee == null) {
                System.out.println("직원을 찾을 수 없습니다: " + employeeNo);
                return false;
            }

            // 2. 부서 이동 처리
            String oldDepartmentCode = employee.getDepartmentCode();
            employee.setDepartmentCode(newDepartmentCode);

            int result = employeeDAO.update(employee);
            if (result > 0) {
                System.out.println("=== 부서 이동 완료 ===");
                System.out.println("직원: " + employee.getEmployeeName());
                System.out.println("이전 부서 코드: " + oldDepartmentCode);
                System.out.println("새 부서 코드: " + newDepartmentCode);
                System.out.println("사유: " + reason);
                return true;
            }

            return false;

        } catch (Exception e) {
            System.err.println("부서 이동 실패: " + e.getMessage());
            return false;
        }
    }

    /**
     * 새 직원 등록
     */
    public boolean registerEmployee(Employee employee) {
        try {
            // 1. 중복 확인
            Employee existingEmployee = employeeDAO.findById(employee.getEmployeeNo());
            if (existingEmployee != null) {
                System.out.println("이미 존재하는 직원 번호입니다: " + employee.getEmployeeNo());
                return false;
            }

            // 2. 직원 등록
            int result = employeeDAO.insert(employee);
            if (result > 0) {
                System.out.println("=== 직원 등록 완료 ===");
                System.out.println("직원명: " + employee.getEmployeeName());
                System.out.println("부서 코드: " + employee.getDepartmentCode());
                System.out.println("급여: " + String.format("%,d원", employee.getSalary()));
                return true;
            }

            return false;

        } catch (Exception e) {
            System.err.println("직원 등록 실패: " + e.getMessage());
            return false;
        }
    }

    /**
     * 부서별 직원 목록과 통계 조회
     */
    public void getDepartmentEmployeeReport(String departmentCode) {
        try {
            List<Employee> employees = employeeDAO.findByDepartment(departmentCode);

            System.out.println("=== " + departmentCode + " 부서 리포트 ===");
            System.out.println("부서 코드: " + departmentCode);
            System.out.println("소속 직원 수: " + employees.size() + "명");

            if (!employees.isEmpty()) {
                // 급여 통계 계산
                int totalSalary = employees.stream().mapToInt(Employee::getSalary).sum();
                double avgSalary = (double) totalSalary / employees.size();
                int maxSalary = employees.stream().mapToInt(Employee::getSalary).max().orElse(0);
                int minSalary = employees.stream().mapToInt(Employee::getSalary).min().orElse(0);

                System.out.println("총 급여: " + String.format("%,d원", totalSalary));
                System.out.println("평균 급여: " + String.format("%.0f원", avgSalary));
                System.out.println("최고 급여: " + String.format("%,d원", maxSalary));
                System.out.println("최저 급여: " + String.format("%,d원", minSalary));

                System.out.println("\n직원 목록:");
                for (Employee emp : employees) {
                    System.out.println("  - " + emp.getEmployeeName() +
                            " (사번: " + emp.getEmployeeNo() +
                            ", 급여: " + String.format("%,d원", emp.getSalary()) + ")");
                }
            } else {
                System.out.println("소속 직원이 없습니다.");
            }

            System.out.println();

        } catch (Exception e) {
            System.err.println("부서 리포트 생성 실패: " + e.getMessage());
        }
    }
}