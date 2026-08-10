package com.tekpyrimed.ems.multithreading;

public class AtomicityExample {

    private volatile int counter = 0;

    public void increment() {

        counter++;
    }

    public int getCounter() {

        return counter;
    }

    public static void runExample() {

        System.out.println(
                "\n===== VISIBILITY VS ATOMICITY ====="
        );

        System.out.println(
                "\nVolatile Provides Visibility"
        );

        System.out.println(
                "See Previous Volatile Demo"
        );

        System.out.println(
                "\nVolatile Does NOT Provide Atomicity"
        );

        AtomicityExample demo =
                new AtomicityExample();

        Runnable task = () -> {

            for (int i = 0; i < 1000; i++) {

                demo.increment();
            }
        };

        Thread t1 =
                new Thread(task, "Thread-1");

        Thread t2 =
                new Thread(task, "Thread-2");

        t1.start();
        t2.start();

        try {

            t1.join();
            t2.join();

        } catch (InterruptedException e) {

            e.printStackTrace();
        }

        System.out.println(
                "\nExpected Counter : 2000"
        );

        System.out.println(
                "Actual Counter : "
                        + demo.getCounter()
        );

        System.out.println(
                "\nvolatile guarantees visibility"
        );

        System.out.println(
                "volatile does NOT make counter++ atomic"
        );
    }
}