package homework.employee;

import homework.employee.exception.*;
import homework.employee.model.Company;
import homework.employee.model.Department;
import homework.employee.model.Employee;
import homework.employee.model.EmployeeStatus;
import homework.employee.storage.CompanyStorage;
import homework.employee.storage.EmployeeStorage;

import java.util.Scanner;

public class EmployeeDemo implements Comands {
    private static Scanner scanner = new Scanner(System.in);
    private static EmployeeStorage employeeStorage = new EmployeeStorage();
    private static CompanyStorage companyStorage = new CompanyStorage();

    public static void main(String[] args) {
        boolean isRun = true;
        initData();

        while (isRun) {
            Comands.printCommands();

            String command = scanner.nextLine();
            switch (command) {
                case EXIT:
                    isRun = false;
                    break;
                case ADD_EMPLOYEE:
                    addEmployee();
                    break;
                case PRINT_ALL_EMPLOYEES:
                    employeeStorage.print();
                    break;
                case SEARCH_EMPLOYEE_BY_ID:
                    searchEmployeeById();
                    break;

                case ADD_COMPANY:
                    addCompany();
                    break;

                case SEARCH_COMPANY_BY_ID:
                    searchCompanyById();
                    break;

                case PRINT_ALL_COMPANIES:
                    companyStorage.print();
                    break;
                case SEARCH_EMPLOYEE_BY_COMPANY:
                    searchEmployeeByCompany();
                    break;
                case SEARCH_EMPLOYEE_BY_COMPANY_ID:
                    searchEmployeeByCompanyId();
                    break;

                case SEARCH_EMPLOYEE_BY_MIN_SALARY:
                    searchEmployeeByMinSalary();
                    break;
                case DELETE_EMPLOYEE_BY_ID:
                    deleteEmployee();
                    break;
                case CHANGE_EMPLOYEES_COMPANY:
                    changeEmployeesCompany();
                    break;
                case PRINT_EMPLOYEE_COMPANY:
                    printEmployeeCompany();
                    break;
                case COUNT_EMPLOYEES_BY_COMPANY:
                    countEmployeesByCompany();
                    break;
                case CALCULATE_TOTAL_SALARY_BY_COMPANY:
                    calculateTotalSalary();
                    break;

                case FIND_EMPLOYEE_WITH_HIGHEST_SALARY:
                    findEmloyeeWithHighestSalary();
                    break;

                case DELETE_COMPANY:
                    deletCompany();
                    break;


                case CHANGE_EMPLOYEE_STATUS:
                    changeEmployeeStatus();
                    break;

                case SEARCH_EMPLOYEE_BY_STATUS:
                    searchAllEmployeesByStatus();
                    break;

                case SHOW_ALL_EMPLOYEES_IN_DEPARTMENT:
                    showAllEmployeesInDepartment();
                    break;

                case CHANGE_EMPLOYEE_SALARY:
                    changeEmployeeSalary();
                    break;

                case PRINT_AVAILABLE_STATUSES:
                    printAvailableStatuses();
                    break;

                case PRINT_AVAILABLE_DEPARTMENTS:
                    printAvailableDepartments();
                    break;

                case SHOW_DEPARTMENT_DESCRIPTION:
                    showDepartmentDescription();
                    break;

                default:
                    System.out.println("Invalid command. Please try again.");

            }

        }
    }


    private static void addCompany() {
        System.out.println("Please input company id name,industry,country");

        String companyDataStr = scanner.nextLine();
        String[] companyDataArr = companyDataStr.split(",");

        Company comp = new Company();

        comp.setCompanyId(companyDataArr[0]);
        comp.setName(companyDataArr[1]);
        comp.setIndustry(companyDataArr[2]);
        comp.setCountry(companyDataArr[3]);

        companyStorage.add(comp);

        System.out.println("Company added!");

    }

    private static void searchEmployeeById() {
        System.out.println("Enter Employee Id");
        String id = scanner.nextLine();
        try {
            employeeStorage.searchById(id);
        } catch (EmployeeNotFoundException e) {
            System.out.println("employee witd " + id + " is not found");
        }

    }

    private static void searchCompanyById() {
        System.out.println("Please input Company id");
        String id = scanner.nextLine();
        try {
            companyStorage.searchById(id);

        } catch (CompanyNotFoundException e) {
            System.out.println("company with " + id + " id is not found ");
        }
    }

    private static void countEmployeesByCompany() {
        System.out.println("Please input Company id");
        String id = scanner.nextLine();
        employeeStorage.getEmployeesByCompanyId(id);
    }

    private static void calculateTotalSalary() {
        System.out.println("Please input Company id for calculate total salary");
        String id = scanner.nextLine();
        employeeStorage.calculateTotalSalary(id);
    }

    public static void searchAllEmployeesByStatus() {
        System.out.println("Please input Status");
        String status = scanner.nextLine();
        EmployeeStatus employeeStatus;
        try {
            employeeStatus = EmployeeStatus.valueOf(status.toUpperCase());

        } catch (IllegalArgumentException e) {
            System.out.println("please input valid Status");
            return;
        }
        try {
            employeeStorage.searchEmpoyeesByStatus(employeeStatus);

        } catch (EmployeeNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void printAvailableStatuses() {
        System.out.println("Available statuses:");
        for (EmployeeStatus status : EmployeeStatus.values()) {
            System.out.println(status);
        }
    }

    private static void printAvailableDepartments() {
        System.out.println("Available Departments:");
        for (Department department : Department.values()) {
            System.out.println(department);
        }
    }


    private static void printEmployeeCompany() {
        System.out.println("Please input Employee id");
        String id = scanner.nextLine();
        Employee employee;
        try {
            employee = employeeStorage.getEmployeeById(id);

        } catch (EmployeeNotFoundException e) {
            System.out.println(e.getMessage());
            return;
        }
        if (employee == null) {
            System.out.println("Նման id-ով աշխատակից չի գտնվել");
        } else {
            System.out.println(employee.getCompany());

        }

    }

    private static void searchEmployeeByMinSalary() {
        System.out.println("Input minimum salary range");
        String minSal = scanner.nextLine();
        try {
            int minimumSalaryValue = Integer.parseInt(minSal);
            employeeStorage.searchBySalary(minimumSalaryValue);
        } catch (NumberFormatException e) {
            System.out.println("Please input a valid number!");

        }
    }

    private static void deleteEmployee() {
        System.out.println("Please input employee's id for DELETING");
        String employeeId = scanner.nextLine();
        employeeStorage.deleteEmployeeById(employeeId);
    }

    private static void deletCompany() {
        System.out.println("Please input Company's id for DELETING");
        String company = scanner.nextLine();
        companyStorage.deleteCompanyById(company);
    }

    private static void searchEmployeeByCompany() {
        System.out.println("Please input Company name");
        String company = scanner.nextLine();
        employeeStorage.searchByCompanyByName(company);
    }

    private static void searchEmployeeByCompanyId() {
        System.out.println("Please input Company Id to show All Employees");
        String id = scanner.nextLine();
        employeeStorage.searchEmployeesByCompanyId(id);
    }

    private static void findEmloyeeWithHighestSalary() {
        employeeStorage.findHighestSlaryEmployee();
    }


    private static void showAllEmployeesInDepartment() {
        System.out.println("Please input department Name");
        String depatmentName = scanner.nextLine();
        try {
            Department department =
                    Department.valueOf(depatmentName.toUpperCase());
            employeeStorage.gelAllEmployeesInDepartment(department);
        } catch (IllegalArgumentException e) {
            System.out.println("please enter Valid department");
        }
    }

    private static void changeEmployeeStatus() {
        System.out.println("Please input Employee Id to To Change Status");
        String id = scanner.nextLine();
        Employee employee;
        try {
            employee = employeeStorage.getEmployeeById(id);

        } catch (EmployeeNotFoundException e) {
            System.out.println(e.getMessage());
            return;
        }

        System.out.println("Current Status: " + employee.getStatus());
        System.out.println("Enter new status:");
        String newStatus = scanner.nextLine();
        try {
            EmployeeStatus employeeStatus =
                    EmployeeStatus.valueOf(newStatus.toUpperCase());
            try {
                employeeStorage.searchEmployeeStatusById(id, employeeStatus);

            } catch (EmployeeAlreadyFiredException e) {
                System.out.println(e.getMessage());
            }
        } catch (IllegalArgumentException e) {
            System.out.println("please enter Valid Status");
        }

    }

    private static void showDepartmentDescription() {
        Department[] values = Department.values();

        for (Department value : values) {
            System.out.println(value);
        }
        System.out.println("Please choose department");
        Scanner scanner = new Scanner(System.in);

        String depDesc = scanner.nextLine();
        try {
            if (depDesc != null && !depDesc.isEmpty()) {
                Department department = Department.valueOf(depDesc.toUpperCase());
                System.out.println("you choose " + department + " country is " + department.getDep());
            } else {
                System.out.println("Department can't be empty");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Wrong Department");
        }

    }

    private static void changeEmployeeSalary() {
        System.out.println("Please input Employee Id to To Change Salary");
        String id = scanner.nextLine();
        Employee employee;
        try {
            employee = employeeStorage.getEmployeeById(id);

        } catch (EmployeeNotFoundException e) {
            System.out.println(e.getMessage());
            return;
        }

        System.out.println("Current Salary: " + employee.getSalary());
        System.out.println("Enter new Salary:");
        int newSalary = Integer.parseInt(scanner.nextLine());
        try {
            employeeStorage.changeEmployeeSalary(id, newSalary);
        } catch (InvalidSalaryException e) {
            System.out.println("please enter Valid Salary");
        }

    }


    private static void initData() {
        Company ItSpace = new Company("1", "It Space", "IT", "Armenia");
        Company MC = new Company("2", "MC", "Sales", "Armenia");

        companyStorage.add(ItSpace);
        companyStorage.add(MC);

        Employee employee1 = new Employee("po1", "poxosyan", "11", 12, ItSpace, "dev", Department.HR);
        Employee employee2 = new Employee("po2", "poxosyan", "22", 12, MC, "sales", Department.SALES);

        try {
            employeeStorage.add(employee1);
            employeeStorage.add(employee2);
        } catch (DuplicateEmployeeException e) {
            System.out.println("Error");
        }
    }

    public static void changeEmployeesCompany() {
        System.out.println("Please input EmployeeID");
        String empId = scanner.nextLine();

        System.out.println("Please input new Company ID");
        String compId = scanner.nextLine();
        Company newComp;
        try {
            newComp = companyStorage.getCompanyById(compId);

        } catch (CompanyNotFoundException e) {
            System.out.println("New company not Found");
            return;

        }

        employeeStorage.changeEmployeeCompany(empId, newComp);

    }

    private static void addEmployee() throws InvalidSalaryException {
        System.out.println("Please input name");
        String employeeName = scanner.nextLine();

        System.out.println("Please input surname");
        String employeeSurName = scanner.nextLine();

        System.out.println("Please input id");
        String employeeId = scanner.nextLine();


        int employeeSalary = 0;
        boolean isValid = false;

        while (!isValid) {
            System.out.println("Please input salary");

            if (scanner.hasNextInt()) {
                employeeSalary = scanner.nextInt();

                if (employeeSalary > 10000000 || employeeSalary <= 0) {
                    System.out.println("Salary must be between 1 and 10.000.000");
                } else {
                    isValid = true;
                }

            } else {
                System.out.println("Please enter numbers only!");
            }

            scanner.nextLine();
        }
        System.out.println("Please input Company Id");

        String employeeCompany = scanner.nextLine();
        Company company;
        try {
            company = companyStorage.getCompanyById(employeeCompany);

        } catch (CompanyNotFoundException e) {
            System.out.println("please input valid company id");
            return;
        }

        System.out.println("Please input position");
        String employeePosition = scanner.nextLine();

        System.out.println("Please input Department");

        String employeeDepartment = scanner.nextLine();
        Department department;

        try {
            department = Department.valueOf(employeeDepartment.toUpperCase());
        } catch (IllegalArgumentException e) {
            System.out.println("Please enter valid Department");
            return;
        }

        try {
            Employee employee = new Employee(
                    employeeName,
                    employeeSurName,
                    employeeId,
                    employeeSalary,
                    company,
                    employeePosition,
                    department
            );

            employeeStorage.add(employee);

        } catch (InvalidSalaryException e) {
            System.out.println(e.getMessage());

        } catch (DuplicateEmployeeException e) {
            System.out.println("Already exists Employee with id");
        }finally {
            System.out.println("Operation finished.");

        }

    }

}