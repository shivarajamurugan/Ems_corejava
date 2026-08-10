package com.tekpyrimed.ems.multithreading;

public class ThreadGroupExample {

    public static void runExample() {

        System.out.println(
                "\n===== THREAD GROUP DEMO ====="
        );

        ThreadGroup reportWorkers =
                new ThreadGroup("ReportWorkers");

        Thread t1 = new Thread(
                reportWorkers,
                () -> {
                    System.out.println(
                            Thread.currentThread().getName()
                                    + " Running"
                    );
                },
                "Report-Thread-1"
        );

        Thread t2 = new Thread(
                reportWorkers,
                () -> {
                    System.out.println(
                            Thread.currentThread().getName()
                                    + " Running"
                    );
                },
                "Report-Thread-2"
        );

        t1.start();
        t2.start();

        System.out.println(
                "Group Name : "
                        + reportWorkers.getName()
        );

        System.out.println(
                "Active Count : "
                        + reportWorkers.activeCount()
        );

        try {

            t1.join();
            t2.join();

        } catch (InterruptedException e) {

            System.out.println(
                    e.getMessage()
            );
        }

        System.out.println(
                "All Threads Completed"
        );
    }
}