package com.tekpyrimed.ems.multithreading;

public class VolatileExample {

    public static void runExample() {

        System.out.println(
                "\n===== VOLATILE VISIBILITY DEMO ====="
        );

        VolatileWorker worker =
                new VolatileWorker();

        Thread thread =
                new Thread(
                        worker,
                        "Volatile-Worker"
                );

        thread.start();

        try {

            Thread.sleep(1000);

        } catch (InterruptedException e) {

            e.printStackTrace();
        }

        System.out.println(
                "\nMain Thread Changing running = false"
        );

        worker.stopWorker();

        try {

            thread.join();

        } catch (InterruptedException e) {

            e.printStackTrace();
        }

        System.out.println(
                "Demo Completed"
        );
    }
}