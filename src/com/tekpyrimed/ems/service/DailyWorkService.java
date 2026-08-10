package com.tekpyrimed.ems.service;

import com.tekpyrimed.ems.model.EmployeeType;

public class DailyWorkService {

    public void performWork(EmployeeType employeeType) {

        switch (employeeType) {

            case DEVELOPER:
                System.out.println(
                        "Develop Features And Fix Bugs"
                );
                break;

            case TESTER:
                System.out.println(
                        "Execute Test Cases And Report Bugs"
                );
                break;

            case HR_EXECUTIVE:
                System.out.println(
                        "Conduct Interviews And Manage Employees"
                );
                break;

            case MANAGER:
                System.out.println(
                        "Allocate Tasks And Review Progress"
                );
                break;

            default:
                System.out.println(
                        "No Work Assigned"
                );
        }
    }
}