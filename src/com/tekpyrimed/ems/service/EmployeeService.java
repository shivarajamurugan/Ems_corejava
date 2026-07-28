package com.tekpyrimed.ems.service;

import com.tekpyrimed.ems.model.Employee;
import com.tekpyrimed.ems.util.ValidationUtil;

import java.util.Scanner;

public class EmployeeService {

    private Employee[] employees = new Employee[100];
    private int count = 0;

    Scanner sc = new Scanner(System.in);

    public void registerEmployee() {

        System.out.println("\n===== EMPLOYEE REGISTRATION =====");

        String employeeId = "EMP" + (count + 1);

        System.out.print("Employee Name : ");
        String employeeName = sc.nextLine();

        if (!ValidationUtil.isValidName(employeeName)) {
            System.out.println("Invalid Employee Name");
            return;
        }

        System.out.print("Age : ");
        int age = sc.nextInt();
        sc.nextLine();

        if (!ValidationUtil.isValidAge(age)) {
            System.out.println("Age must be between 18 and 60");
            return;
        }

        System.out.print("Gender : ");
        String gender = sc.nextLine();

        System.out.print("Email : ");
        String email = sc.nextLine();

        if (!ValidationUtil.isValidEmail(email)) {
            System.out.println("Invalid Email");
            return;
        }

        System.out.print("Department : ");
        String department = sc.nextLine();

        System.out.print("Employee Type : ");
        String employeeType = sc.nextLine();

        System.out.print("Salary : ");
        double salary = sc.nextDouble();
        sc.nextLine();

        if (!ValidationUtil.isValidSalary(salary)) {
            System.out.println("Salary must be greater than 0");
            return;
        }

        System.out.print("Joining Date : ");
        String joiningDate = sc.nextLine();

        String employeeStatus = "Active";

        employees[count] = new Employee(
                employeeId,
                employeeName,
                age,
                gender,
                email,
                department,
                employeeType,
                salary,
                joiningDate,
                employeeStatus
        );

        count++;

        System.out.println("\nEmployee Registered Successfully");
        System.out.println("Employee ID : " + employeeId);
    }

    public void viewEmployees() {

        System.out.println("\n========== EMPLOYEE LIST ==========");

        if (count == 0) {
            System.out.println("No Employees Found");
            return;
        }

        for (int i = 0; i < count; i++) {

            Employee emp = employees[i];

            System.out.println("\n-----------------------------------");
            System.out.println("Employee ID    : " + emp.getEmployeeId());
            System.out.println("Name           : " + emp.getEmployeeName());
            System.out.println("Age            : " + emp.getAge());
            System.out.println("Gender         : " + emp.getGender());
            System.out.println("Email          : " + emp.getEmail());
            System.out.println("Department     : " + emp.getDepartment());
            System.out.println("Type           : " + emp.getEmployeeType());
            System.out.println("Salary         : " + emp.getSalary());
            System.out.println("Joining Date   : " + emp.getJoiningDate());
            System.out.println("Status         : " + emp.getEmployeeStatus());
            System.out.println("-----------------------------------");
        }
    }

    public void searchEmployee() {

        System.out.print("Enter Employee ID : ");
        String id = sc.nextLine();

        for (int i = 0; i < count; i++) {

            if (employees[i].getEmployeeId().equalsIgnoreCase(id)) {

                System.out.println("Employee Found");
                System.out.println("Name : " +
                        employees[i].getEmployeeName());

                return;
            }
        }

        System.out.println("Employee Not Found");
    }

    public void updateEmployee() {

        System.out.print("Enter Employee ID : ");
        String employeeId = sc.nextLine();

        for (int i = 0; i < count; i++) {

            if (employees[i].getEmployeeId().equalsIgnoreCase(employeeId)) {

                System.out.println("\n1. Update Email");
                System.out.println("2. Update Salary");
                System.out.println("3. Update Status");

                System.out.print("Enter Choice : ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Enter New Email : ");
                        employees[i].setEmail(sc.nextLine());
                        System.out.println("Email Updated Successfully");
                        break;

                    case 2:
                        System.out.print("Enter New Salary : ");
                        employees[i].setSalary(sc.nextDouble());
                        sc.nextLine();
                        System.out.println("Salary Updated Successfully");
                        break;

                    case 3:
                        System.out.print("Enter New Status : ");
                        employees[i].setEmployeeStatus(sc.nextLine());
                        System.out.println("Status Updated Successfully");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }

                return;
            }
        }

        System.out.println("Employee Not Found");
    }

    public void deleteEmployee() {

        System.out.print("Enter Employee ID : ");
        String employeeId = sc.nextLine();

        for (int i = 0; i < count; i++) {

            if (employees[i].getEmployeeId().equalsIgnoreCase(employeeId)) {

                for (int j = i; j < count - 1; j++) {
                    employees[j] = employees[j + 1];
                }

                employees[count - 1] = null;
                count--;

                System.out.println("Employee Deleted Successfully");
                return;
            }
        }

        System.out.println("Employee Not Found");
    }

    public void dailyWork() {

        System.out.print("Enter Employee ID : ");
        String employeeId = sc.nextLine();

        System.out.print("Enter Today's Work : ");
        String work = sc.nextLine();

        System.out.println("\nWork Saved Successfully");
        System.out.println("Employee ID : " + employeeId);
        System.out.println("Work : " + work);
    }
}

