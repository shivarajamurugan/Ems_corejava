package com.tekpyrimed.ems.service;

import com.tekpyrimed.ems.model.Employee;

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

        System.out.print("Age : ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Gender : ");
        String gender = sc.nextLine();

        System.out.print("Email : ");
        String email = sc.nextLine();

        System.out.print("Department : ");
        String department = sc.nextLine();

        System.out.print("Employee Type : ");
        String employeeType = sc.nextLine();

        System.out.print("Salary : ");
        double salary = sc.nextDouble();
        sc.nextLine();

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

        System.out.println("\n===== EMPLOYEE LIST =====");

        if (count == 0) {
            System.out.println("No Employees Found");
            return;
        }

        for (int i = 0; i < count; i++) {

            Employee emp = employees[i];

            System.out.println("--------------------------------");
            System.out.println("Employee ID     : " + emp.getEmployeeId());
            System.out.println("Employee Name   : " + emp.getEmployeeName());
            System.out.println("Age             : " + emp.getAge());
            System.out.println("Gender          : " + emp.getGender());
            System.out.println("Email           : " + emp.getEmail());
            System.out.println("Department      : " + emp.getDepartment());
            System.out.println("Employee Type   : " + emp.getEmployeeType());
            System.out.println("Salary          : " + emp.getSalary());
            System.out.println("Joining Date    : " + emp.getJoiningDate());
            System.out.println("Status          : " + emp.getEmployeeStatus());
        }
    }
}

