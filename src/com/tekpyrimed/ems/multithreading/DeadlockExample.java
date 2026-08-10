package com.tekpyrimed.ems.multithreading;

public class DeadlockExample {

    public static void deadlockDemo() {

        System.out.println(
                "\n===== INTENTIONAL DEADLOCK DEMO ====="
        );

        Object employeeLock = new Object();
        Object reportLock = new Object();

        Thread t1 = new Thread(() -> {

            synchronized (employeeLock) {

                System.out.println(
                        "Thread-1 Locked employeeLock"
                );

                try {
                    Thread.sleep(100);
                } catch (Exception e) {
                }

                System.out.println(
                        "Thread-1 Waiting For reportLock"
                );

                synchronized (reportLock) {

                    System.out.println(
                            "Thread-1 Acquired reportLock"
                    );
                }
            }

        });

        Thread t2 = new Thread(() -> {

            synchronized (reportLock) {

                System.out.println(
                        "Thread-2 Locked reportLock"
                );

                try {
                    Thread.sleep(100);
                } catch (Exception e) {
                }

                System.out.println(
                        "Thread-2 Waiting For employeeLock"
                );

                synchronized (employeeLock) {

                    System.out.println(
                            "Thread-2 Acquired employeeLock"
                    );
                }
            }

        });

        t1.setDaemon(true);
        t2.setDaemon(true);

        t1.start();
        t2.start();

        try {
            Thread.sleep(500);
        } catch (Exception e) {
        }

        System.out.println(
                "\nDeadlock Occurred Successfully"
        );

        System.out.println(
                "Both Threads Are Waiting Forever"
        );
    }

    public static void preventionDemo() {

        System.out.println(
                "\n===== DEADLOCK PREVENTION DEMO ====="
        );

        Object employeeLock = new Object();
        Object reportLock = new Object();

        Thread t1 = new Thread(() -> {

            synchronized (employeeLock) {

                System.out.println(
                        "Thread-1 Locked employeeLock"
                );

                try {
                    Thread.sleep(100);
                } catch (Exception e) {
                }

                synchronized (reportLock) {

                    System.out.println(
                            "Thread-1 Locked reportLock"
                    );
                }
            }

            System.out.println(
                    "Thread-1 Completed"
            );

        });

        Thread t2 = new Thread(() -> {

            synchronized (employeeLock) {

                System.out.println(
                        "Thread-2 Locked employeeLock"
                );

                try {
                    Thread.sleep(100);
                } catch (Exception e) {
                }

                synchronized (reportLock) {

                    System.out.println(
                            "Thread-2 Locked reportLock"
                    );
                }
            }

            System.out.println(
                    "Thread-2 Completed"
            );

        });

        t1.start();
        t2.start();

        try {

            t1.join();
            t2.join();

        } catch (InterruptedException e) {

            e.printStackTrace();
        }

        System.out.println(
                "\nBoth Threads Completed Successfully"
        );

        System.out.println(
                "Deadlock Prevented Using Same Lock Order"
        );
    }
}