package com.tekpyrimed.ems.multithreading;

public class VolatileWorker implements Runnable {

    private volatile boolean running = true;

    @Override
    public void run() {

        System.out.println(
                "Worker Started : "
                        + Thread.currentThread().getName()
        );

        while (running) {

            try {

                System.out.println(
                        "Worker Running..."
                );

                Thread.sleep(300);

            } catch (InterruptedException e) {

                e.printStackTrace();
            }
        }

        System.out.println(
                "Worker Stopped"
        );
    }

    public void stopWorker() {

        running = false;
    }
}