package com.tekpyrimed.ems.multithreading;


public class RaceCondition {

    public static void runDemo() {

        System.out.println(
                "\n===== RACE CONDITION DEMO ====="
        );

        SalaryAccount account =
                new SalaryAccount();

        System.out.println(
                "Initial Salary : "
                        + account.getSalary()
        );

        Runnable task = () -> {

            for (int i = 0; i < 1000; i++) {

                account.incrementSalary();
            }

            System.out.println(
                    Thread.currentThread().getName()
                            + " Completed"
            );
        };

        Thread t1 = new Thread(
                task,
                "Worker-1"
        );

        Thread t2 = new Thread(
                task,
                "Worker-2"
        );

        t1.start();
        t2.start();

        try {

            t1.join();
            t2.join();

        } catch (InterruptedException e) {

            e.printStackTrace();
        }

        System.out.println(
                "\nExpected Salary : 52000"
        );

        System.out.println(
                "Actual Salary : "
                        + account.getSalary()
        );

        System.out.println(
                "\nRace Condition Demonstration Completed"
        );
    }
}