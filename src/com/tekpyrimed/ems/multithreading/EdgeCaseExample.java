package com.tekpyrimed.ems.multithreading;

import java.util.concurrent.*;

public class EdgeCaseExample {

    public static void runExample() {

        System.out.println(
                "\n===== EDGE CASE DEMO ====="
        );

        runDirectly();

        startTwice();

        interruptSleepingThread();

        interruptJoin();

        submitAfterShutdown();

        callableException();

        futureWaits();

        deadlockPrevention();

        volatileAtomicity();
    }

    // E1
    private static void runDirectly() {

        System.out.println(
                "\nE1 : run() Directly"
        );

        Thread thread = new Thread(() -> {

            System.out.println(
                    "Current Thread : "
                            + Thread.currentThread().getName()
            );

        });

        thread.run();
    }

    // E2
    private static void startTwice() {

        System.out.println(
                "\nE2 : start() Twice"
        );

        Thread thread = new Thread(() -> {

            System.out.println(
                    "Thread Running"
            );
        });

        try {

            thread.start();

            thread.start();

        } catch (IllegalThreadStateException e) {

            System.out.println(
                    "Expected Exception : "
                            + e.getClass().getSimpleName()
            );
        }
    }

    // E3
    private static void interruptSleepingThread() {

        System.out.println(
                "\nE3 : Interrupt Sleeping Thread"
        );

        Thread worker = new Thread(() -> {

            try {

                Thread.sleep(5000);

            } catch (InterruptedException e) {

                System.out.println(
                        "InterruptedException Handled"
                );
            }
        });

        worker.start();

        worker.interrupt();

        try {
            worker.join();
        } catch (Exception e) {
        }
    }

    // E4
    private static void interruptJoin() {

        System.out.println(
                "\nE4 : Interrupt Join"
        );

        Thread worker = new Thread(() -> {

            try {
                Thread.sleep(2000);
            } catch (Exception e) {
            }
        });

        Thread interrupter = new Thread(() -> {

            try {

                Thread.sleep(500);

                Thread.currentThread()
                        .getThreadGroup()
                        .interrupt();

            } catch (Exception e) {
            }
        });

        worker.start();
        interrupter.start();

        try {

            worker.join();

        } catch (InterruptedException e) {

            System.out.println(
                    "Join Interrupted"
            );
        }
    }

    // E5
    private static void submitAfterShutdown() {

        System.out.println(
                "\nE5 : Submit After Shutdown"
        );

        ExecutorService executor =
                Executors.newFixedThreadPool(1);

        executor.shutdown();

        try {

            executor.submit(() -> {
            });

        } catch (RejectedExecutionException e) {

            System.out.println(
                    "Expected Exception : "
                            + e.getClass().getSimpleName()
            );
        }
    }

    // E6
    private static void callableException() {

        System.out.println(
                "\nE6 : Callable Exception"
        );

        ExecutorService executor =
                Executors.newFixedThreadPool(1);

        Future<Integer> future =
                executor.submit(() -> {

                    throw new RuntimeException(
                            "Demo Exception"
                    );
                });

        try {

            future.get();

        } catch (Exception e) {

            System.out.println(
                    "ExecutionException Handled"
            );
        }

        executor.shutdown();
    }

    // E7
    private static void futureWaits() {

        System.out.println(
                "\nE7 : Future Waits"
        );

        ExecutorService executor =
                Executors.newFixedThreadPool(1);

        Future<String> future =
                executor.submit(() -> {

                    Thread.sleep(1000);

                    return "Completed";
                });

        try {

            System.out.println(
                    "Waiting For Result..."
            );

            System.out.println(
                    future.get()
            );

        } catch (Exception e) {
        }

        executor.shutdown();
    }

    // E8
    private static void deadlockPrevention() {

        System.out.println(
                "\nE8 : Deadlock Prevention"
        );

        Object lock1 = new Object();
        Object lock2 = new Object();

        Runnable task = () -> {

            synchronized (lock1) {

                synchronized (lock2) {

                    System.out.println(
                            Thread.currentThread().getName()
                                    + " Completed"
                    );
                }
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

        } catch (Exception e) {
        }

        System.out.println(
                "No Deadlock"
        );
    }

    // E9
    private static void volatileAtomicity() {

        System.out.println(
                "\nE9 : volatile counter++"
        );

        class Counter {

            volatile int count = 0;

            void increment() {

                count++;
            }
        }

        Counter counter =
                new Counter();

        Runnable task = () -> {

            for (int i = 0; i < 1000; i++) {

                counter.increment();
            }
        };

        Thread t1 =
                new Thread(task);

        Thread t2 =
                new Thread(task);

        t1.start();
        t2.start();

        try {

            t1.join();
            t2.join();

        } catch (Exception e) {
        }

        System.out.println(
                "Expected : 2000"
        );

        System.out.println(
                "Actual : "
                        + counter.count
        );
    }
}