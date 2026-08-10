package com.tekpyrimed.ems.multithreading;

public class ObjectLockExample {

    public static void runExample() {

        System.out.println(
                "\n===== OBJECT LOCK DEMO ====="
        );

        salaryUpdateDemo();

        objectLockDemo();
    }

    private static void salaryUpdateDemo() {

        SalaryAccount account =
                new SalaryAccount();

        Runnable task = () -> {

            for (int i = 0; i < 1000; i++) {

                account.incrementSalaryWithBlock();
            }
        };

        Thread t1 =
                new Thread(task, "Worker-1");

        Thread t2 =
                new Thread(task, "Worker-2");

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
    }

    private static void objectLockDemo() {

        System.out.println(
                "\n===== OBJECT LOCK EXAMPLE ====="
        );

        SalaryAccount emp1 =
                new SalaryAccount();

        SalaryAccount emp2 =
                new SalaryAccount();

        Thread t1 = new Thread(() -> {

            synchronized (emp1) {

                System.out.println(
                        Thread.currentThread().getName()
                                + " Entered emp1 Lock"
                );

                try {
                    Thread.sleep(1000);
                } catch (Exception e) {
                }

                System.out.println(
                        Thread.currentThread().getName()
                                + " Leaving emp1 Lock"
                );
            }

        }, "Thread-1");

        Thread t2 = new Thread(() -> {

            synchronized (emp2) {

                System.out.println(
                        Thread.currentThread().getName()
                                + " Entered emp2 Lock"
                );

                try {
                    Thread.sleep(1000);
                } catch (Exception e) {
                }

                System.out.println(
                        Thread.currentThread().getName()
                                + " Leaving emp2 Lock"
                );
            }

        }, "Thread-2");

        t1.start();
        t2.start();

        try {

            t1.join();
            t2.join();

        } catch (InterruptedException e) {

            e.printStackTrace();
        }

        System.out.println(
                "\nemp1 and emp2 have different object locks"
        );
    }
}