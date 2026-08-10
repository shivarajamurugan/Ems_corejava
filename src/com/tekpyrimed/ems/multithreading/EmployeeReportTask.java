package com.tekpyrimed.ems.multithreading;

public class EmployeeReportTask implements Runnable {

    @Override
    public void run() {

        System.out.println(
                "Employee report started"
        );

        System.out.println(
                "Thread Name : "
                        + Thread.currentThread().getName()
        );

        System.out.println(
                "Employee report completed"
        );
    }
}