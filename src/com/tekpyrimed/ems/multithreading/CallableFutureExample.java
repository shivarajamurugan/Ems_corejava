package com.tekpyrimed.ems.multithreading;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableFutureExample {

    public static void runExample() {

        System.out.println(
                "\n===== CALLABLE AND FUTURE DEMO ====="
        );

        ExecutorService executor =
                Executors.newFixedThreadPool(2);

        Callable<Integer> employeeCountTask = () -> {

            System.out.println(
                    "Running On : "
                            + Thread.currentThread().getName()
            );

            Thread.sleep(1000);

            return 10;
        };

        Future<Integer> future =
                executor.submit(employeeCountTask);

        System.out.println(
                "Before get() isDone() : "
                        + future.isDone()
        );

        try {

            Integer count = future.get();

            System.out.println(
                    "Total Employees = "
                            + count
            );

        } catch (InterruptedException |
                 ExecutionException e) {

            System.out.println(
                    e.getMessage()
            );
        }

        System.out.println(
                "After get() isDone() : "
                        + future.isDone()
        );

        failureDemo(executor);

        executor.shutdown();
    }

    private static void failureDemo(
            ExecutorService executor) {

        System.out.println(
                "\n===== CALLABLE FAILURE DEMO ====="
        );

        Callable<Integer> failedTask = () -> {

            throw new RuntimeException(
                    "Something Went Wrong"
            );
        };

        Future<Integer> future =
                executor.submit(failedTask);

        try {

            future.get();

        } catch (InterruptedException e) {

            System.out.println(
                    e.getMessage()
            );

        } catch (ExecutionException e) {

            System.out.println(
                    "ExecutionException Caught"
            );

            System.out.println(
                    "Cause : "
                            + e.getCause().getMessage()
            );
        }
    }
}