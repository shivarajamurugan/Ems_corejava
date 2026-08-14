package ems_applications;

import ems_applications.model.Employee;
import ems_applications.operations.Curd_operations;
import ems_applications.operations.Curd_operations;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Curd_operations dao = new Curd_operations();

        while(true) {

            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee By ID");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");

            System.out.print("Enter Choice : ");
            int choice = sc.nextInt();

            switch(choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Enter Name : ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email : ");
                    String email = sc.nextLine();

                    System.out.print("Enter Salary : ");
                    double salary = sc.nextDouble();

                    sc.nextLine();

                    System.out.print("Enter Department : ");
                    String department = sc.nextLine();

                    Employee employee =
                            new Employee(name,email,salary,department);

                    if(dao.addEmployee(employee))
                        System.out.println("Employee Added Successfully");
                    else
                        System.out.println("Failed");

                    break;

                case 2:

                    List<Employee> employees =
                            dao.getAllEmployees();

                    if(employees.isEmpty()) {
                        System.out.println("No Employees Found");
                    } else {
                        employees.forEach(System.out::println);
                    }

                    break;

                case 3:

                    System.out.print("Enter Employee ID : ");
                    int id = sc.nextInt();

                    Employee emp =
                            dao.getEmployeeById(id);

                    if(emp != null)
                        System.out.println(emp);
                    else
                        System.out.println("Employee Not Found");

                    break;

                case 4:

                    System.out.print("Enter Employee ID : ");
                    int updateId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Name : ");
                    String newName = sc.nextLine();

                    System.out.print("Enter Email : ");
                    String newEmail = sc.nextLine();

                    System.out.print("Enter Salary : ");
                    double newSalary = sc.nextDouble();

                    sc.nextLine();

                    System.out.print("Enter Department : ");
                    String newDepartment = sc.nextLine();

                    Employee updateEmp =
                            new Employee(
                                    updateId,
                                    newName,
                                    newEmail,
                                    newSalary,
                                    newDepartment
                            );

                    if(dao.updateEmployee(updateEmp))
                        System.out.println("Updated Successfully");
                    else
                        System.out.println("Update Failed");

                    break;

                case 5:

                    System.out.print("Enter Employee ID : ");
                    int deleteId = sc.nextInt();

                    if(dao.deleteEmployee(deleteId))
                        System.out.println("Deleted Successfully");
                    else
                        System.out.println("Delete Failed");

                    break;

                case 6:

                    System.out.println("Thank You");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}