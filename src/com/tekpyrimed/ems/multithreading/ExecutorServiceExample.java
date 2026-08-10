package com.tekpyrimed.ems.multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServiceExample {

    public static void runExample() {

        System.out.println(
                "\n===== EXECUTOR SERVICE DEMO ====="
        );

        ExecutorService executor =
                Executors.newFixedThreadPool(2);

        Runnable totalEmployeeTask = () -> {

            System.out.println(
                    "Task : Total Employee Count"
            );

            System.out.println(
                    "Thread : "
                            + Thread.currentThread().getName()
            );

            System.out.println(
                    "Total Employees : 10"
            );
        };

        Runnable activeEmployeeTask = () -> {

            System.out.println(
                    "\nTask : Active Employee Count"
            );

            System.out.println(
                    "Thread : "
                            + Thread.currentThread().getName()
            );

            System.out.println(
                    "Active Employees : 8"
            );
        };

        Runnable averageSalaryTask = () -> {

            System.out.println(
                    "\nTask : Average Salary"
            );

            System.out.println(
                    "Thread : "
                            + Thread.currentThread().getName()
            );

            System.out.println(
                    "Average Salary : 50000"
            );
        };

        executor.submit(totalEmployeeTask);
        executor.submit(activeEmployeeTask);
        executor.submit(averageSalaryTask);

        executor.shutdown();

        System.out.println(
                "\nExecutor Shutdown Successfully"
        );
    }
}