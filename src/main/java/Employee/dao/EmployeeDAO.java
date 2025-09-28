package Employee.dao;

import Employee.model.Employee;

import java.util.List;

/**
 * 직원 데이터 액세스를 위한 DAO 인터페이스
 * 모든 기본 CRUD 작업과 비즈니스 요구사항을 정의
 */
public interface EmployeeDAO {

    // ===== 기본 CRUD 작업 =====

    /**
     * 모든 직원 조회
     *
     * @return 전체 직원 목록
     */
    List<Employee> findAll();

    /**
     * 직원 번호로 직원 조회
     *
     * @param employeeNo 직원 번호
     * @return 해당 직원 정보, 없으면 null
     */
    Employee findById(int employeeNo);

    /**
     * 새 직원 추가
     *
     * @param employee 추가할 직원 정보
     * @return 추가된 행 수
     */
    int insert(Employee employee);

    /**
     * 직원 정보 수정
     *
     * @param employee 수정할 직원 정보
     * @return 수정된 행 수
     */
    int update(Employee employee);

    /**
     * 직원 삭제
     *
     * @param employeeNo 삭제할 직원 번호
     * @return 삭제된 행 수
     */
    int delete(int employeeNo);

    // ===== 비즈니스 요구사항 메소드 =====

    /**
     * 부서별 직원 조회
     *
     * @param departmentCode 부서 코드
     * @return 해당 부서의 직원 목록
     */
    List<Employee> findByDepartment(String departmentCode);

    /**
     * 급여 범위로 직원 조회
     *
     * @param minSalary 최소 급여
     * @param maxSalary 최대 급여
     * @return 해당 급여 범위의 직원 목록
     */
    List<Employee> findBySalaryRange(int minSalary, int maxSalary);
}