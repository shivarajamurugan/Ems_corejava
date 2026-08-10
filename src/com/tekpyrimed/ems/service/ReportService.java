package com.tekpyrimed.ems.service;

import com.tekpyrimed.ems.model.Department;
import com.tekpyrimed.ems.model.Employee;
import com.tekpyrimed.ems.model.EmployeeStatus;
import com.tekpyrimed.ems.model.EmployeeType;

import java.util.List;
import java.util.TreeMap;

public class ReportService {

    private final EmployeeService employeeService;

    public ReportService(EmployeeService employeeService) {

        this.employeeService = employeeService;
    }

    public void totalEmployees() {

        List<Employee> employees =
                employeeService.getAllEmployees();

        if (employees.isEmpty()) {

            System.out.println(
                    "No Employees Found"
            );

            return;
        }

        System.out.println(
                "\n======================================================================"
        );

        System.out.println(
                "                      TOTAL EMPLOYEE REPORT"
        );

        System.out.println(
                "======================================================================"
        );

        System.out.printf(
                "%-10s %-15s %-20s %-15s%n",
                "ID",
                "NAME",
                "DEPARTMENT",
                "STATUS"
        );

        System.out.println(
                "----------------------------------------------------------------------"
        );

        for (Employee employee : employees) {

            System.out.printf(
                    "%-10s %-15s %-20s %-15s%n",
                    employee.getEmployeeId(),
                    employee.getEmployeeName(),
                    employee.getDepartment(),
                    employee.getEmployeeStatus()
            );
        }

        System.out.println(
                "----------------------------------------------------------------------"
        );

        System.out.println(
                "Total Employees : "
                        + employees.size()
        );

        System.out.println(
                "======================================================================"
        );
    }

    public void activeEmployees() {

        System.out.println(
                "\n======================================================================"
        );

        System.out.println(
                "                      ACTIVE EMPLOYEE REPORT"
        );

        System.out.println(
                "======================================================================"
        );

        System.out.printf(
                "%-10s %-15s %-20s %-15s%n",
                "ID",
                "NAME",
                "DEPARTMENT",
                "STATUS"
        );

        System.out.println(
                "----------------------------------------------------------------------"
        );

        int count = 0;

        for (Employee employee :
                employeeService.getAllEmployees()) {

            if (employee.getEmployeeStatus()
                    == EmployeeStatus.ACTIVE) {

                count++;

                System.out.printf(
                        "%-10s %-15s %-20s %-15s%n",
                        employee.getEmployeeId(),
                        employee.getEmployeeName(),
                        employee.getDepartment(),
                        employee.getEmployeeStatus()
                );
            }
        }

        System.out.println(
                "----------------------------------------------------------------------"
        );

        System.out.println(
                "Total Active Employees : "
                        + count
        );

        System.out.println(
                "======================================================================"
        );
    }

    public void inactiveEmployees() {

        System.out.println(
                "\n======================================================================"
        );

        System.out.println(
                "                     INACTIVE EMPLOYEE REPORT"
        );

        System.out.println(
                "======================================================================"
        );

        System.out.printf(
                "%-10s %-15s %-20s %-15s%n",
                "ID",
                "NAME",
                "DEPARTMENT",
                "STATUS"
        );

        System.out.println(
                "----------------------------------------------------------------------"
        );

        int count = 0;

        for (Employee employee :
                employeeService.getAllEmployees()) {

            if (employee.getEmployeeStatus()
                    == EmployeeStatus.INACTIVE) {

                count++;

                System.out.printf(
                        "%-10s %-15s %-20s %-15s%n",
                        employee.getEmployeeId(),
                        employee.getEmployeeName(),
                        employee.getDepartment(),
                        employee.getEmployeeStatus()
                );
            }
        }

        System.out.println(
                "----------------------------------------------------------------------"
        );

        System.out.println(
                "Total Inactive Employees : "
                        + count
        );

        System.out.println(
                "======================================================================"
        );
    }

    public void suspendedEmployees() {

        int count = 0;

        for (Employee employee :
                employeeService.getAllEmployees()) {

            if (employee.getEmployeeStatus()
                    == EmployeeStatus.SUSPENDED) {

                count++;
            }
        }

        System.out.println(
                "\n================================="
        );

        System.out.println(
                "      SUSPENDED EMPLOYEES"
        );

        System.out.println(
                "================================="
        );

        System.out.printf(
                "%-25s %-10d%n",
                "TOTAL SUSPENDED",
                count
        );

        System.out.println(
                "================================="
        );
    }

    public void highestSalary() {

        List<Employee> employees =
                employeeService.getAllEmployees();

        if (employees.isEmpty()) {

            System.out.println(
                    "No Employees Found"
            );

            return;
        }

        Employee highest = employees.get(0);

        for (Employee employee : employees) {

            if (employee.getSalary()
                    > highest.getSalary()) {

                highest = employee;
            }
        }

        System.out.println(
                "\n=============================================================="
        );

        System.out.println(
                "                HIGHEST SALARY REPORT"
        );

        System.out.println(
                "=============================================================="
        );

        System.out.printf(
                "%-10s %-15s %-20s %-15s%n",
                "ID",
                "NAME",
                "DEPARTMENT",
                "SALARY"
        );

        System.out.println(
                "--------------------------------------------------------------"
        );

        System.out.printf(
                "%-10s %-15s %-20s %-15.2f%n",
                highest.getEmployeeId(),
                highest.getEmployeeName(),
                highest.getDepartment(),
                highest.getSalary()
        );

        System.out.println(
                "=============================================================="
        );
    }

    public void lowestSalary() {

        List<Employee> employees =
                employeeService.getAllEmployees();

        if (employees.isEmpty()) {

            System.out.println(
                    "No Employees Found"
            );

            return;
        }

        Employee lowest = employees.get(0);

        for (Employee employee : employees) {

            if (employee.getSalary()
                    < lowest.getSalary()) {

                lowest = employee;
            }
        }

        System.out.println(
                "\n=============================================================="
        );

        System.out.println(
                "                 LOWEST SALARY REPORT"
        );

        System.out.println(
                "=============================================================="
        );

        System.out.printf(
                "%-10s %-15s %-20s %-15s%n",
                "ID",
                "NAME",
                "DEPARTMENT",
                "SALARY"
        );

        System.out.println(
                "--------------------------------------------------------------"
        );

        System.out.printf(
                "%-10s %-15s %-20s %-15.2f%n",
                lowest.getEmployeeId(),
                lowest.getEmployeeName(),
                lowest.getDepartment(),
                lowest.getSalary()
        );

        System.out.println(
                "=============================================================="
        );
    }

    public void averageSalary() {

        List<Employee> employees =
                employeeService.getAllEmployees();

        if (employees.isEmpty()) {

            System.out.println(
                    "No Employees Found"
            );

            return;
        }

        double total = 0;

        for (Employee employee : employees) {

            total += employee.getSalary();
        }

        double averageSalary =
                total / employees.size();

        System.out.println(
                "\n================================="
        );

        System.out.println(
                "        SALARY REPORT"
        );

        System.out.println(
                "================================="
        );

        System.out.printf(
                "%-20s %-15s%n",
                "TOTAL EMPLOYEES",
                employees.size()
        );

        System.out.printf(
                "%-20s %-15.2f%n",
                "AVERAGE SALARY",
                averageSalary
        );

        System.out.println(
                "================================="
        );
    }

    public void departmentWiseCount() {

        System.out.println(
                "\n==============================================="
        );

        System.out.println(
                "           DEPARTMENT REPORT"
        );

        System.out.println(
                "==============================================="
        );

        System.out.printf(
                "%-30s %-10s%n",
                "DEPARTMENT",
                "COUNT"
        );

        System.out.println(
                "-----------------------------------------------"
        );

        for (Department department :
                Department.values()) {

            int count = 0;

            for (Employee employee :
                    employeeService.getAllEmployees()) {

                if (employee.getDepartment()
                        == department) {

                    count++;
                }
            }

            System.out.printf(
                    "%-30s %-10d%n",
                    department,
                    count
            );
        }

        System.out.println(
                "==============================================="
        );
    }

    public void employeeTypeWiseCount() {

        System.out.println(
                "\n====================================="
        );

        System.out.println(
                "      EMPLOYEE TYPE REPORT"
        );

        System.out.println(
                "====================================="
        );

        System.out.printf(
                "%-20s %-10s%n",
                "EMPLOYEE TYPE",
                "COUNT"
        );

        System.out.println(
                "-------------------------------------"
        );

        for (EmployeeType employeeType :
                EmployeeType.values()) {

            int count = 0;

            for (Employee employee :
                    employeeService.getAllEmployees()) {

                if (employee.getEmployeeType()
                        == employeeType) {

                    count++;
                }
            }

            System.out.printf(
                    "%-20s %-10d%n",
                    employeeType,
                    count
            );
        }

        System.out.println(
                "====================================="
        );
    }

    public void sortedEmployees() {

        TreeMap<String, Employee> sortedEmployees =
                new TreeMap<>();

        for (Employee employee :
                employeeService.getAllEmployees()) {

            sortedEmployees.put(
                    employee.getEmployeeId(),
                    employee
            );
        }

        System.out.println(
                "\n===== SORTED EMPLOYEE REPORT ====="
        );

        if (sortedEmployees.isEmpty()) {

            System.out.println(
                    "No Employees Found"
            );

            return;
        }

        for (Employee employee :
                sortedEmployees.values()) {

            System.out.println(employee);
            System.out.println(
                    "--------------------------------"
            );
        }
    }
}