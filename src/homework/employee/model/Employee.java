package homework.employee.model;

import homework.employee.exception.InvalidSalaryException;

import java.util.Objects;

public class Employee {
    private String name;
    private String surname;
    private String employeeId;

    private int salary;
    private Company company;
    private String position;

    private Department department;
    private EmployeeStatus status;

    public void setStatus(EmployeeStatus status) {
        this.status = status;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }


    public EmployeeStatus getStatus() {
        return status;
    }

    public Employee() {
    }

    public Employee(String name, String surname, String employeeId, int salary, Company company, String position,
                    EmployeeStatus status, Department department) throws InvalidSalaryException {
        this.name = name;
        this.surname = surname;
        this.employeeId = employeeId;
        setSalary(salary);
        this.company = company;
        this.position = position;
        this.status = status;
        this.department = department;
    }

    public Employee(String name, String surname, String employeeId, int salary, Company company, String position, Department department) throws InvalidSalaryException {
        this.name = name;
        this.surname = surname;
        this.employeeId = employeeId;
        setSalary(salary);
        this.company = company;
        this.position = position;
        this.status = EmployeeStatus.ACTIVE;
        this.department = department;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String emplyeeId) {
        this.employeeId = emplyeeId;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) throws InvalidSalaryException {
        if (salary <= 0 || salary > 10000000) {
            throw new InvalidSalaryException("Salary will be only posive number and max Salary is 10.000.000");
        } else this.salary = salary;

    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;

    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Objects.equals(employeeId, employee.employeeId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeId);
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", salary='" + salary + '\'' +
                ", company='" + company + '\'' +
                ", position='" + position + '\'' +
                ", id='" + employeeId + '\'' +
                ", Status='" + status + '\'' +
                ", Department='" + department + '\'' +

                '}';

    }
}
