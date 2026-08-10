package com.tekpyrimed.ems.multithreading;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

public class InvokeExample {

    public static void runExample() {

        System.out.println(
                "\n===== invokeAll() DEMO ====="
        );

        invokeAllDemo();

        System.out.println(
                "\n===== invokeAny() DEMO ====="
        );

        invokeAnyDemo();
    }

    private static void invokeAllDemo() {

        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        Callable<Integer> totalEmployeesTask = () -> {

            System.out.println(
                    "TotalEmployeesTask : "
                            + Thread.currentThread().getName()
            );

            return 10;
        };

        Callable<Integer> activeEmployeesTask = () -> {

            System.out.println(
                    "ActiveEmployeesTask : "
                            + Thread.currentThread().getName()
            );

            return 8;
        };

        Callable<Integer> inactiveEmployeesTask = () -> {

            System.out.println(
                    "InactiveEmployeesTask : "
                            + Thread.currentThread().getName()
            );

            return 2;
        };

        List<Callable<Integer>> tasks =
                Arrays.asList(
                        totalEmployeesTask,
                        activeEmployeesTask,
                        inactiveEmployeesTask
                );

        try {

            List<Future<Integer>> results =
                    executor.invokeAll(tasks);

            System.out.println(
                    "\nTotal Employees : "
                            + results.get(0).get()
            );

            System.out.println(
                    "Active Employees : "
                            + results.get(1).get()
            );

            System.out.println(
                    "Inactive Employees : "
                            + results.get(2).get()
            );

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        executor.shutdown();
    }

    private static void invokeAnyDemo() {

        ExecutorService executor =
                Executors.newFixedThreadPool(2);

        Callable<String> task1 = () -> {

            Thread.sleep(300);

            return "Fast Task";
        };

        Callable<String> task2 = () -> {

            Thread.sleep(600);

            return "Slow Task";
        };

        try {

            String result =
                    executor.invokeAny(
                            Arrays.asList(task1, task2)
                    );

            System.out.println(
                    "First Completed : "
                            + result
            );

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        executor.shutdown();
    }
}