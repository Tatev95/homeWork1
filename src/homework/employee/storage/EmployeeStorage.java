package homework.employee.storage;

import homework.employee.exception.DuplicateEmployeeException;
import homework.employee.exception.EmployeeAlreadyFiredException;
import homework.employee.exception.EmployeeNotFoundException;
import homework.employee.model.Company;
import homework.employee.model.Department;
import homework.employee.model.Employee;
import homework.employee.model.EmployeeStatus;

public class EmployeeStorage {

    private Employee[] array = new Employee[3];
    private int size = 0;


    public void add(Employee emp) throws DuplicateEmployeeException {
        boolean isFoundEmployee = false;
        for (int i = 0; i < size; i++) {
            if (array[i].getEmployeeId().equalsIgnoreCase(emp.getEmployeeId())) {
                isFoundEmployee = true;
            }
        }
        if (!isFoundEmployee) {
            if (size == array.length) {
                extend();
            }
            array[size++] = emp;
            System.out.println("Employee added!!!");
        } else throw new DuplicateEmployeeException("Already exists Employee with id");


    }

    public void deleteEmployeeById(String id) {
        for (int i = 0; i < size; i++) {
            if (array[i].getEmployeeId().equalsIgnoreCase(id)) {
                System.out.println();
                for (int j = i; j < size - 1; j++) {
                    array[j] = array[j + 1];
                }
                array[size - 1] = null;
                size--;
                System.out.println("Empoyee Deleted");
                return;
            }
        }

    }

    private void extend() {
        Employee[] tmp = new Employee[array.length + 10];
        System.arraycopy(array, 0, tmp, 0, array.length);
        array = tmp;
    }


    public void print() {
        if (size == 0) {
            System.out.println("Աշխատակիցներ չկան");
        }
        for (int i = 0; i < size; i++) {
            System.out.println(array[i]);
        }
        System.out.println();
    }


    public void searchById(String id) throws EmployeeNotFoundException {
        boolean isFoundEmployee = false;
        for (int i = 0; i < size; i++) {
            if (array[i].getEmployeeId().equalsIgnoreCase(id)) {
                System.out.println(array[i] + " ");
                isFoundEmployee = true;
            }
        }
        if (!isFoundEmployee) {
            throw new EmployeeNotFoundException("Employee with ID + id + not found");
        }
    }

    public void searchByCompany(Company company) {
        boolean isFoundEmployee = false;

        for (int i = 0; i < size; i++) {
            if (array[i].getCompany().getCompanyId().equalsIgnoreCase(company.getCompanyId())) {
                System.out.println(array[i] + " ");
                isFoundEmployee = true;
            }
        }
        if (!isFoundEmployee) {
            System.out.println("No employees found for company " + company);
        }
    }

    public void findHighestSlaryEmployee() {
        int maxSalary = 0;
        Employee maxSalemployee = new Employee();

        for (int i = 0; i < size; i++) {
            if (array[i].getSalary() > maxSalary) {
                maxSalary = (array[i].getSalary());
                maxSalemployee = array[i];
            }
        }
        System.out.println(maxSalemployee);
    }

    public void searchByCompanyByName(String company) {
        boolean isFoundEmployee = false;

        for (int i = 0; i < size; i++) {
            if (array[i].getCompany().getName().equalsIgnoreCase(company)) {
                System.out.println(array[i] + " ");
                isFoundEmployee = true;
            }
        }
        if (!isFoundEmployee) {
            System.out.println("No employees found for company " + company);
        }
    }

    public Employee getEmployeeById(String id) throws EmployeeNotFoundException {

        for (int i = 0; i < size; i++) {
            if (array[i].getEmployeeId().equalsIgnoreCase(id)) {
                return array[i];
            }
        }
        throw new EmployeeNotFoundException("There is not employee with " + id);
    }


    public void getEmployeesByCompanyId(String id) {
        int employeeCount = 0;
        for (int i = 0; i < size; i++) {
            if (array[i].getCompany().getCompanyId().equalsIgnoreCase(id)) {
                employeeCount++;
            }
        }
        System.out.println("There are " + employeeCount + " employees in the company");
    }

    public void changeEmployeeCompany(String employeeId, Company company) {
        boolean isFoundEmployee = false;
        for (int i = 0; i < size; i++) {
            if (array[i].getEmployeeId().equalsIgnoreCase(employeeId)) {
                System.out.println(array[i] + " ");
                array[i].setCompany(company);
                isFoundEmployee = true;
                System.out.println("Employee's company changed successfully");
            }
        }
        if (!isFoundEmployee) {
            System.out.println("Employee not found");
        }
    }

    public void changeEmployeeSalary(String employeeId, int Salary) {
        boolean isFoundEmployee = false;
        for (int i = 0; i < size; i++) {
            if (array[i].getEmployeeId().equalsIgnoreCase(employeeId)) {
                System.out.println(array[i] + " ");
                array[i].setSalary(Salary);
                isFoundEmployee = true;
                System.out.println("Employee's Salary changed successfully");
            }
        }
        if (!isFoundEmployee) {
            System.out.println("Employee not found");
        }
    }


    public void calculateTotalSalary(String id) {
        int totalSalary = 0;
        for (int i = 0; i < size; i++) {
            if (array[i].getCompany().getCompanyId().equalsIgnoreCase(id)) {
                totalSalary += array[i].getSalary();
            }
        }
        System.out.println("total salary" + totalSalary);

    }

    public void gelAllEmployeesInDepartment(Department department) {
        boolean isFound = false;
        for (int i = 0; i < size; i++) {
            if (array[i].getDepartment() == department) {
                System.out.println(array[i]);
                isFound = true;
            }
        }
        if (!isFound) {
            System.out.println("There is no employees in this Department");

        }
    }

    public void searchEmployeesByCompanyId(String companyId) {
        boolean isFoundEmployee = false;

        for (int i = 0; i < size; i++) {
            if (array[i].getCompany().getCompanyId().equalsIgnoreCase(companyId)) {
                System.out.println(array[i] + " ");
                isFoundEmployee = true;
            }
        }
        if (!isFoundEmployee) {
            System.out.println("No employees found for company with id " + companyId);
        }
    }

    public void searchBySalary(int minSalary) {
        boolean isFoundEmployee = false;

        for (int i = 0; i < size; i++) {
            if (array[i].getSalary() >= minSalary) {
                System.out.println(array[i] + " ");
                isFoundEmployee = true;
            }
        }
        if (!isFoundEmployee) {
            System.out.println("No employees found for company " + minSalary);
        }
    }

    public void searchEmpoyeesByStatus(EmployeeStatus status) throws EmployeeNotFoundException {
        boolean isFoundEmployee = false;
        for (int i = 0; i < size; i++) {
            if (array[i].getStatus() == status) {
                System.out.println(array[i] + " ");
                isFoundEmployee = true;
            }
        }
        if (!isFoundEmployee) {
            throw new EmployeeNotFoundException("there is no employee with status " + status);
        }
    }


    public void searchEmpoyeesByDepartment(Department department) throws EmployeeNotFoundException {
        boolean isFoundEmployee = false;
        for (int i = 0; i < size; i++) {
            if (array[i].getDepartment() == department) {
                System.out.println(array[i] + " ");
                isFoundEmployee = true;
            }
        }
        if (!isFoundEmployee) {
            throw new EmployeeNotFoundException("there is no employee with department " + department);
        }
    }

    public void searchEmployeeStatusById(String id, EmployeeStatus status) throws EmployeeAlreadyFiredException {
        boolean isFoundEmployee = false;

        for (int i = 0; i < size; i++) {
            if (array[i].getEmployeeId().equalsIgnoreCase(id)) {

                isFoundEmployee = true;
                if (array[i].getStatus() == EmployeeStatus.FIRED && status == EmployeeStatus.FIRED) {
                    throw new EmployeeAlreadyFiredException("Error: Employee" + array[i].getEmployeeId() + " is already fired.");
                }
                array[i].setStatus(status);
                System.out.println("Employee's status has changed successfully");
                break;

            }
        }
        if (!isFoundEmployee) {
            System.out.println("No employees found with id " + id);
        }

    }

}
