package com.tekpyrimed.ems.service;

import com.tekpyrimed.ems.exception.EmployeeNotFoundException;
import com.tekpyrimed.ems.model.Department;
import com.tekpyrimed.ems.model.Employee;
import com.tekpyrimed.ems.model.EmployeeStatus;
import com.tekpyrimed.ems.model.EmployeeType;
import com.tekpyrimed.ems.util.EmployeeIdGenerator;
import com.tekpyrimed.ems.util.ValidationUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class EmployeeService {

    private final List<Employee> employees;
    private final Map<String, Employee> employeeMap;
    private final Set<Department> departments;
    private final LinkedList<String> dailyWorkQueue;

    private final Scanner sc;

    private final DailyWorkService dailyWorkService =
            new DailyWorkService();

    public EmployeeService() {

        employees = new ArrayList<>();
        employeeMap = new HashMap<>();
        departments = new HashSet<>();
        dailyWorkQueue = new LinkedList<>();

        sc = new Scanner(System.in);
    }

    public void registerEmployee() {

        System.out.println("\n===== EMPLOYEE REGISTRATION =====");

        String employeeName;

        while (true) {

            System.out.print("Employee Name : ");
            employeeName = sc.nextLine();

            if (ValidationUtil.isValidName(employeeName)) {
                break;
            }

            System.out.println(
                    "Invalid Name. Try Again."
            );
        }

        int age;

        while (true) {

            System.out.print("Age : ");

            try {

                age = Integer.parseInt(
                        sc.nextLine()
                );

                if (ValidationUtil.isValidAge(age)) {
                    break;
                }

            } catch (Exception e) {
            }

            System.out.println(
                    "Age must be between 18 and 60."
            );
        }

        System.out.print("Gender : ");
        String gender = sc.nextLine();

        String email;

        while (true) {

            System.out.print("Email : ");
            email = sc.nextLine();

            if (ValidationUtil.isValidEmail(email)) {
                break;
            }

            System.out.println(
                    "Invalid Email. Try Again."
            );
        }

        String mobile;

        while (true) {

            System.out.print(
                    "Mobile Number : "
            );

            mobile = sc.nextLine();

            if (ValidationUtil.isValidMobile(mobile)) {
                break;
            }

            System.out.println(
                    "Invalid Mobile Number. Try Again."
            );
        }

        System.out.println("\nDepartments");
        System.out.println("1. SOFTWARE_DEVELOPMENT");
        System.out.println("2. QUALITY_ASSURANCE");
        System.out.println("3. HUMAN_RESOURCES");
        System.out.println("4. PROJECT_MANAGEMENT");

        System.out.print("Choose Department : ");

        int deptChoice = sc.nextInt();
        sc.nextLine();

        Department department =
                Department.values()[deptChoice - 1];

        System.out.println("\nEmployee Types");
        System.out.println("1. DEVELOPER");
        System.out.println("2. TESTER");
        System.out.println("3. HR_EXECUTIVE");
        System.out.println("4. MANAGER");

        System.out.print("Choose Employee Type : ");

        int typeChoice = sc.nextInt();
        sc.nextLine();

        EmployeeType employeeType =
                EmployeeType.values()[typeChoice - 1];

        double salary;

        while (true) {

            System.out.print("Salary : ");

            try {

                salary = Double.parseDouble(
                        sc.nextLine()
                );

                if (ValidationUtil.isValidSalary(
                        salary)) {

                    break;
                }

            } catch (Exception e) {
            }

            System.out.println(
                    "Salary Must Be Greater Than 0"
            );
        }

        System.out.print("Joining Date : ");
        String joiningDate = sc.nextLine();

        Employee employee = new Employee(
                EmployeeIdGenerator.generateEmployeeId(),
                employeeName,
                age,
                gender,
                email,
                mobile,
                department,
                employeeType,
                EmployeeStatus.ACTIVE,
                salary,
                joiningDate
        );

        System.out.print(
                "\nSave Employee? (Y/N) : "
        );

        String confirmation =
                sc.nextLine();

        if (!confirmation.equalsIgnoreCase("Y")) {

            System.out.println(
                    "Employee Registration Cancelled"
            );

            return;
        }

        employees.add(employee);

        employeeMap.put(
                employee.getEmployeeId(),
                employee
        );

        departments.add(
                employee.getDepartment()
        );

        System.out.println(
                "\nEmployee Registered Successfully"
        );

        System.out.println(
                "Employee ID : "
                        + employee.getEmployeeId()
        );
    }

    public void viewEmployees() {

        if (employees.isEmpty()) {

            System.out.println(
                    "No Employees Found"
            );
            return;
        }

        System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------");

        System.out.printf(
                "%-10s %-15s %-5s %-8s %-25s %-12s %-20s %-12s %-15s %-10s%n",
                "ID",
                "NAME",
                "AGE",
                "GENDER",
                "EMAIL",
                "MOBILE",
                "DEPARTMENT",
                "TYPE",
                "SALARY",
                "STATUS"
        );

        System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------");

        for (Employee employee : employees) {

            System.out.printf(
                    "%-10s %-15s %-5d %-8s %-25s %-12s %-20s %-12s %-15.2f %-10s%n",
                    employee.getEmployeeId(),
                    employee.getEmployeeName(),
                    employee.getAge(),
                    employee.getGender(),
                    employee.getEmail(),
                    employee.getMobileNumber(),
                    employee.getDepartment(),
                    employee.getEmployeeType(),
                    employee.getSalary(),
                    employee.getEmployeeStatus()
            );
        }

        System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------");
        }


    public void searchEmployee() {

        System.out.print(
                "Enter Employee ID : "
        );

        String employeeId = sc.nextLine();

        Employee employee =
                findEmployeeById(employeeId);

        System.out.println(employee);
    }

    public void updateEmployee() {

        System.out.print(
                "Enter Employee ID : "
        );

        String employeeId = sc.nextLine();

        Employee employee =
                findEmployeeById(employeeId);

        System.out.println("\n1. Update Email");
        System.out.println("2. Update Mobile");
        System.out.println("3. Update Salary");
        System.out.println("4. Update Status");

        System.out.print("Enter Choice : ");

        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

            case 1:

                System.out.print(
                        "New Email : "
                );

                employee.setEmail(
                        sc.nextLine()
                );

                break;

            case 2:

                System.out.print(
                        "New Mobile : "
                );

                employee.setMobileNumber(
                        sc.nextLine()
                );

                break;

            case 3:

                System.out.print(
                        "New Salary : "
                );

                employee.setSalary(
                        sc.nextDouble()
                );

                sc.nextLine();

                break;

            case 4:

                System.out.println(
                        "1.ACTIVE"
                );

                System.out.println(
                        "2.INACTIVE"
                );

                System.out.println(
                        "3.SUSPENDED"
                );

                int statusChoice =
                        sc.nextInt();

                sc.nextLine();

                employee.setEmployeeStatus(
                        EmployeeStatus.values()
                                [statusChoice - 1]
                );

                break;

            default:

                System.out.println(
                        "Invalid Choice"
                );

                return;
        }

        System.out.println(
                "Employee Updated Successfully"
        );
    }

    public void deleteEmployee() {

        System.out.print(
                "Enter Employee ID : "
        );

        String employeeId =
                sc.nextLine();

        Employee employee =
                findEmployeeById(employeeId);

        System.out.println(employee);

        System.out.print(
                "\nAre You Sure To Delete? (Y/N) : "
        );

        String confirmation =
                sc.nextLine();

        if (confirmation.equalsIgnoreCase("Y")) {

            employees.remove(employee);

            employeeMap.remove(
                    employee.getEmployeeId()
            );

            System.out.println(
                    "Employee Deleted Successfully"
            );
        }
    }

    public void dailyWork() {

        System.out.print(
                "Enter Employee ID : "
        );

        String employeeId =
                sc.nextLine();

        Employee employee =
                findEmployeeById(employeeId);

        System.out.print(
                "Enter Today's Work : "
        );

        String work =
                sc.nextLine();

        dailyWorkQueue.add(
                employee.getEmployeeId()
                        + " -> "
                        + work
        );

        dailyWorkService.performWork(
                employee.getEmployeeType()
        );

        System.out.println(
                "Work Added Successfully"
        );
    }

    public void viewDailyWorkQueue() {

        System.out.println(
                "\n===== DAILY WORK QUEUE ====="
        );

        if (dailyWorkQueue.isEmpty()) {

            System.out.println(
                    "No Work Available"
            );

            return;
        }

        for (String work : dailyWorkQueue) {

            System.out.println(work);
        }
    }

    public void viewDepartments() {

        System.out.println(
                "\n===== DEPARTMENTS ====="
        );

        for (Department department :
                departments) {

            System.out.println(
                    department
            );
        }
    }

    public List<Employee> getAllEmployees() {

        return employees;
    }

    private Employee findEmployeeById(
            String employeeId) {

        Employee employee =
                employeeMap.get(employeeId);

        if (employee == null) {

            throw new EmployeeNotFoundException(
                    "Employee Not Found : "
                            + employeeId
            );
        }

        return employee;
    }
}