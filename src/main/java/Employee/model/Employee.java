package Employee.model;

import java.util.Objects;

public class Employee {
    private int employeeNo;
    private String employeeName;
    private int salary;
    private String departmentCode;

    public Employee(int employeeNo, String employeeName, int salary, String departmentCode) {
        this.employeeNo = employeeNo;
        this.employeeName = employeeName;
        this.salary = salary;
        this.departmentCode = departmentCode;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return employeeNo == employee.employeeNo && salary == employee.salary && Objects.equals(employeeName, employee.employeeName) && Objects.equals(departmentCode, employee.departmentCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeNo, employeeName, departmentCode, salary);
    }

    public int getEmployeeNo() {
        return employeeNo;
    }

    public void setEmployeeNo(int employeeNo) {
        this.employeeNo = employeeNo;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getDepartmentCode() {
        return departmentCode;
    }

    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
}
