package com.tekpyrimed.ems.multithreading;

public class LifecycleDemo {

    public static void runDemo() {

        System.out.println(
                "\n===== THREAD LIFECYCLE DEMO ====="
        );

        Thread thread = new Thread(() -> {

            try {

                System.out.println(
                        "Worker Started : "
                                + Thread.currentThread().getName()
                );

                Thread.sleep(500);

                System.out.println(
                        "Worker Completed"
                );

            } catch (InterruptedException e) {

                System.out.println(
                        "Worker Interrupted"
                );
            }

        });

        // STEP 1
        System.out.println(
                "\n1. State Before Start : "
                        + thread.getState()
        );

        // STEP 2
        thread.setName("Lifecycle-Report");

        System.out.println(
                "2. Thread Name : "
                        + thread.getName()
        );

        // STEP 3
        thread.start();

        System.out.println(
                "3. State After Start : "
                        + thread.getState()
        );

        try {

            Thread.sleep(100);

            // STEP 4
            System.out.println(
                    "4. State During Sleep : "
                            + thread.getState()
            );

            // STEP 5
            System.out.println(
                    "5. isAlive() : "
                            + thread.isAlive()
            );

            // STEP 6
            System.out.println(
                    "6. Waiting Using join()..."
            );

            thread.join();

            // STEP 7
            System.out.println(
                    "7. isAlive() After Join : "
                            + thread.isAlive()
            );

            // STEP 8
            System.out.println(
                    "8. Final State : "
                            + thread.getState()
            );

        } catch (InterruptedException e) {

            e.printStackTrace();
        }

        directRunDemo();
    }

    private static void directRunDemo() {

        System.out.println(
                "\n===== run() vs start() ====="
        );

        Thread thread = new Thread(() -> {

            System.out.println(
                    "Current Thread : "
                            + Thread.currentThread().getName()
            );
        });

        System.out.println(
                "Calling run() directly..."
        );

        thread.run();

        System.out.println(
                "Main Thread : "
                        + Thread.currentThread().getName()
        );
    }
}