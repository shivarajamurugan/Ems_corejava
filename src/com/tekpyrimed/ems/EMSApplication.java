package com.tekpyrimed.ems;

import com.tekpyrimed.ems.model.User;
import com.tekpyrimed.ems.service.EmployeeService;
import com.tekpyrimed.ems.service.LoginService;
import com.tekpyrimed.ems.service.RegisterService;
import com.tekpyrimed.ems.util.WelcomeScreen;

import java.util.Scanner;

public class EMSApplication {

    public static void main(String[] args) {

        WelcomeScreen.display();

        Scanner sc = new Scanner(System.in);

        User[] users = new User[100];
        int[] countRef = {0};

        RegisterService registerService =
                new RegisterService(users, countRef);

        LoginService loginService =
                new LoginService(users, countRef);

        EmployeeService employeeService =
                new EmployeeService();

        while (true) {

            System.out.println("\n===== EMS =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    registerService.register();
                    break;

                case 2:

                    if (loginService.login()) {

                        System.out.println("\nLogin Successful");

                        showDashboard(sc, employeeService);

                    } else {

                        System.out.println("\nInvalid Username or Password");
                    }

                    break;

                case 3:
                    System.out.println("Application Closed");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    public static void showDashboard(
            Scanner sc,
            EmployeeService employeeService) {

        while (true) {

            System.out.println("\n========== DASHBOARD ==========");
            System.out.println("1. Employee Management");
            System.out.println("2. Reports");
            System.out.println("3. Logout");

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    showEmployeeManagement(sc, employeeService);
                    break;

                case 2:
                    showReports(sc);
                    break;

                case 3:
                    System.out.println("Logout Successful");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    public static void showEmployeeManagement(
            Scanner sc,
            EmployeeService employeeService) {

        while (true) {

            System.out.println("\n===== EMPLOYEE MANAGEMENT =====");
            System.out.println("1. Employee Registration");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Daily Work");
            System.out.println("7. Back");

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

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

    public static void showReports(Scanner sc) {

        while (true) {

            System.out.println("\n===== REPORTS =====");
            System.out.println("1. Total Employees");
            System.out.println("2. Active Employees");
            System.out.println("3. Back");

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("Total Employees Report");
                    break;

                case 2:
                    System.out.println("Active Employees Report");
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}