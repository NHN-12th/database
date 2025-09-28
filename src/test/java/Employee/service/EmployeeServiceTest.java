package Employee.service;

import static org.junit.jupiter.api.Assertions.*;

import Employee.dao.EmployeeDAO;
import Employee.dao.impl.EmployeeDAOImpl;
import Employee.model.Employee;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * EmployeeService를 테스트하는 JUnit 5 테스트 클래스
 */
public class EmployeeServiceTest {

    private EmployeeService employeeService;
    private EmployeeDAO employeeDAO;

    @BeforeEach
    void setUp() {
        employeeService = new EmployeeService();
        employeeDAO = new EmployeeDAOImpl();

        System.out.println("EmployeeService 테스트 준비 완료");
    }

    @AfterEach
    void tearDown() {
        // 테스트 데이터 정리
        employeeDAO.delete(8001);
        employeeDAO.delete(8002);
        System.out.println("EmployeeService 테스트 데이터 정리 완료\n");
    }

    @Test
    @DisplayName("직원 등록 성공 테스트")
    void testRegisterEmployee() {
        // Given
        Employee newEmployee = new Employee(8001, "김서비스", 3200000, "D001");

        // When
        boolean result = employeeService.registerEmployee(newEmployee);

        // Then
        assertTrue(result, "직원 등록이 성공해야 함");

        // 실제로 등록되었는지 확인
        Employee savedEmployee = employeeDAO.findById(8001);
        assertNotNull(savedEmployee, "등록된 직원을 조회할 수 있어야 함");
        assertEquals("김서비스", savedEmployee.getEmployeeName());
        assertEquals("D001", savedEmployee.getDepartmentCode());
        assertEquals(3200000, savedEmployee.getSalary());
    }

    @Test
    @DisplayName("중복 직원 등록 실패 테스트")
    void testRegisterDuplicateEmployee() {
        // Given - 먼저 직원 등록
        Employee employee1 = new Employee(8001, "김서비스1", 3200000, "D001");
        employeeService.registerEmployee(employee1);

        // When - 같은 번호로 다시 등록 시도
        Employee employee2 = new Employee(8001, "김서비스2", 3500000, "D002");
        boolean result = employeeService.registerEmployee(employee2);

        // Then
        assertFalse(result, "중복 직원 번호는 등록이 실패해야 함");
    }

    @Test
    @DisplayName("직원 승진 성공 테스트")
    void testPromoteEmployee() {
        // Given - 먼저 직원 등록
        Employee employee = new Employee(8001, "김서비스", 3200000, "D001");
        employeeService.registerEmployee(employee);

        // When
        boolean result = employeeService.promoteEmployee(8001, 500000);

        // Then
        assertTrue(result, "승진 처리가 성공해야 함");

        // 급여가 실제로 증가했는지 확인
        Employee promotedEmployee = employeeDAO.findById(8001);
        assertEquals(3700000, promotedEmployee.getSalary(), "급여가 500,000원 증가해야 함");
    }

    @Test
    @DisplayName("존재하지 않는 직원 승진 실패 테스트")
    void testPromoteNonExistentEmployee() {
        // When
        boolean result = employeeService.promoteEmployee(9999, 500000);

        // Then
        assertFalse(result, "존재하지 않는 직원의 승진은 실패해야 함");
    }

    @Test
    @DisplayName("직원 부서 이동 성공 테스트")
    void testTransferEmployee() {
        // Given
        Employee employee = new Employee(8001, "김서비스", 3200000, "D001");
        employeeService.registerEmployee(employee);

        // When
        boolean result = employeeService.transferEmployee(8001, "D002", "업무 역량 강화");

        // Then
        assertTrue(result, "부서 이동이 성공해야 함");

        // 실제로 부서가 변경되었는지 확인
        Employee transferredEmployee = employeeDAO.findById(8001);
        assertEquals("D002", transferredEmployee.getDepartmentCode(), "부서 코드가 변경되어야 함");
    }

    @Test
    @DisplayName("존재하지 않는 직원 부서 이동 실패 테스트")
    void testTransferNonExistentEmployee() {
        // When
        boolean result = employeeService.transferEmployee(9999, "D002", "테스트");

        // Then
        assertFalse(result, "존재하지 않는 직원의 부서 이동은 실패해야 함");
    }

    @Test
    @DisplayName("부서별 직원 리포트 정상 실행 테스트")
    void testGetDepartmentEmployeeReport() {
        // Given
        Employee employee1 = new Employee(8001, "김서비스1", 3200000, "D001");
        Employee employee2 = new Employee(8002, "김서비스2", 3500000, "D001");
        employeeService.registerEmployee(employee1);
        employeeService.registerEmployee(employee2);

        // When & Then - 예외가 발생하지 않아야 함
        assertDoesNotThrow(() -> {
            employeeService.getDepartmentEmployeeReport("D001");
        }, "부서별 리포트 조회가 정상적으로 실행되어야 함");
    }

    @Test
    @DisplayName("빈 부서 리포트 정상 실행 테스트")
    void testGetEmptyDepartmentEmployeeReport() {
        // When & Then - 예외가 발생하지 않아야 함
        assertDoesNotThrow(() -> {
            employeeService.getDepartmentEmployeeReport("D999"); // 존재하지 않는 부서
        }, "빈 부서 리포트 조회도 정상적으로 실행되어야 함");
    }
}