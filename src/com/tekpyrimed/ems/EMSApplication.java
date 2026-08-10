package com.tekpyrimed.ems;

import com.tekpyrimed.ems.exception.InvalidLoginException;
import com.tekpyrimed.ems.multithreading.*;
import com.tekpyrimed.ems.service.EmployeeService;
import com.tekpyrimed.ems.service.LoginService;
import com.tekpyrimed.ems.service.ReportService;
import com.tekpyrimed.ems.util.WelcomeScreen;

import java.util.Scanner;

public class EMSApplication {

    public static void main(String[] args) {

        WelcomeScreen.display();

        Scanner sc = new Scanner(System.in);

        LoginService loginService = new LoginService();
        EmployeeService employeeService = new EmployeeService();
        ReportService reportService = new ReportService(employeeService);

        while (true) {

            System.out.println("\n========== EMS ==========");
            System.out.println("1. Login");
            System.out.println("2. Exit");
            System.out.println("\n=========================");

            System.out.print("Enter Choice : ");

            int choice;
            try {

                choice = Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Please enter numbers only.");
                continue;
            }

            switch (choice) {

                case 1:

                    int attempts = 0;

                    while (attempts < loginService.getMaxLoginAttempts()) {

                        try {

                            System.out.print("Username : ");
                            String username = sc.nextLine();

                            System.out.print("Password : ");
                            String password = sc.nextLine();

                            if (loginService.login(username, password)) {

                                System.out.println("\nLogin Successful");

                                showDashboard(
                                        sc,
                                        employeeService,
                                        reportService
                                );

                                break;
                            }

                        } catch (InvalidLoginException e) {

                            attempts++;

                            System.out.println("\n" + e.getMessage());

                            System.out.println(
                                    "Remaining Attempts : "
                                            + (loginService.getMaxLoginAttempts()
                                            - attempts)
                            );
                        }
                    }

                    if (attempts == loginService.getMaxLoginAttempts()) {

                        System.out.println(
                                "\nMaximum Login Attempts Reached."
                        );

                        System.out.println("Application Closed.");

                        System.exit(0);
                    }

                    break;

                case 2:

                    System.out.println("Application Closed.");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }

    private static void showDashboard(
            Scanner sc,
            EmployeeService employeeService,
            ReportService reportService) {

        while (true) {

            System.out.println("\n========== DASHBOARD ==========");
            System.out.println("1. Employee Management");
            System.out.println("2. Reports");
            System.out.println("3. Multithreading Demo");
            System.out.println("4. Logout");
            System.out.println("\n===============================");

            System.out.print("Enter Choice : ");

            int choice;
            try {

                choice = Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Please enter numbers only.");
                continue;
            }

            switch (choice) {

                case 1:
                    showEmployeeManagement(sc, employeeService);
                    break;

                case 2:
                    showReports(sc, reportService);
                    break;

                case 3:
                    showMultithreadingMenu(sc);
                    break;

                case 4:
                    System.out.println("Logout Successful");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    private static void showEmployeeManagement(
            Scanner sc,
            EmployeeService employeeService) {

        while (true) {

            System.out.println("\n===== EMPLOYEE MANAGEMENT =====");
            System.out.println("1. Register Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Daily Work");
            System.out.println("7. Back");

            System.out.print("Enter Choice : ");

            int choice;
            try {

                choice = Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Please enter numbers only.");
                continue;
            }

            switch (choice) {

                case 1:
                    employeeService.registerEmployee();
                    break;

                case 2:
                    employeeService.viewEmployees();
                    break;

                case 3:
                    employeeService.searchEmployee();
                    break;

                case 4:
                    employeeService.updateEmployee();
                    break;

                case 5:
                    employeeService.deleteEmployee();
                    break;

                case 6:
                    employeeService.dailyWork();
                    break;

                case 7:
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    private static void showReports(
            Scanner sc,
            ReportService reportService) {

        while (true) {

            System.out.println("\n===== REPORTS =====");

            System.out.println("1. Total Employees");
            System.out.println("2. Active Employees");
            System.out.println("3. Inactive Employees");
            System.out.println("4. Suspended Employees");
            System.out.println("5. Highest Salary");
            System.out.println("6. Lowest Salary");
            System.out.println("7. Average Salary");
            System.out.println("8. Department Wise Count");
            System.out.println("9. Employee Type Wise Count");
            System.out.println("10. Back");
            System.out.println("\n=====================");

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    reportService.totalEmployees();
                    break;

                case 2:
                    reportService.activeEmployees();
                    break;

                case 3:
                    reportService.inactiveEmployees();
                    break;

                case 4:
                    reportService.suspendedEmployees();
                    break;

                case 5:
                    reportService.highestSalary();
                    break;

                case 6:
                    reportService.lowestSalary();
                    break;

                case 7:
                    reportService.averageSalary();
                    break;

                case 8:
                    reportService.departmentWiseCount();
                    break;

                case 9:
                    reportService.employeeTypeWiseCount();
                    break;

                case 10:
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    private static void showMultithreadingMenu(
            Scanner sc) {

        while (true) {

            System.out.println("\n===== MULTITHREADING DEMO =====");

            System.out.println("1. Thread and Runnable");
            System.out.println("2. Thread Lifecycle and Methods");
            System.out.println("3. Race Condition");
            System.out.println("4. Fix Race Condition - synchronized");
            System.out.println("5. Object Lock and Class Lock");
            System.out.println("6. Deadlock Demo");
            System.out.println("7. Deadlock Prevention Demo");
            System.out.println("8. ThreadGroup");
            System.out.println("9. ExecutorService Thread Pool");
            System.out.println("10. Callable and Future");
            System.out.println("11. invokeAll and invokeAny");
            System.out.println("12. volatile - Visibility");
            System.out.println("13. Edge Cases");
            System.out.println("0. Back");

            System.out.print("Enter Choice : ");

            int choice;

            try {

                choice = Integer.parseInt(
                        sc.nextLine()
                );

            } catch (Exception e) {

                System.out.println(
                        "Please enter numbers only."
                );

                continue;
            }

            switch (choice) {

                case 1:
                    ThreadDemoService.threadAndRunnableDemo();
                    break;

                case 2:
                    LifecycleDemo.runDemo();
                    break;

                case 3:
                    RaceCondition.runDemo();
                    break;

                case 4:
                    SynchronizedDemo.runDemo();
                    break;

                case 5:
                    ObjectLockExample.runExample();
                    ClassLockExample.runExample();
                    break;

                case 6:
                    DeadlockExample.deadlockDemo();
                    break;

                case 7:
                    DeadlockExample.preventionDemo();
                    break;

                case 8:
                    ThreadGroupExample.runExample();
                    break;

                case 9:
                    ExecutorServiceExample.runExample();
                    break;

                case 10:
                    CallableFutureExample.runExample();
                    break;

                case 11:
                    InvokeExample.runExample();
                    break;

                case 12:
                    VolatileExample.runExample();
                    break;

                case 13:
                    EdgeCaseExample.runExample();
                    break;

                case 0:
                    return;

                default:
                    System.out.println(
                            "Invalid Choice"
                    );
            }
        }
    }
}