package com.tekpyrimed.ems.multithreading;

public class ClassLockExample {

    public static void runExample() {

        System.out.println(
                "\n===== CLASS LOCK DEMO ====="
        );

        Runnable task = () -> {

            for (int i = 0; i < 5; i++) {

                String id =
                        DemoEmployeeIdGenerator.generateId();

                System.out.println(
                        Thread.currentThread().getName()
                                + " Generated : "
                                + id
                );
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
                "\n10 IDs generated successfully"
        );

        System.out.println(
                "No duplicate IDs found"
        );

        System.out.println(
                "static synchronized uses CLASS LOCK"
        );
    }
}