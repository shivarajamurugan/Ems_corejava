package com.tekpyrimed.ems.multithreading;

public class ThreadDemoService {

    public static void threadAndRunnableDemo() {

        System.out.println(
                "\n===== THREAD AND RUNNABLE DEMO ====="
        );

        EmployeeReportThread thread =
                new EmployeeReportThread();

        thread.setName("Report-Thread");

        EmployeeReportTask task =
                new EmployeeReportTask();

        Thread runnableThread =
                new Thread(task);

        runnableThread.setName(
                "Report-Runnable"
        );

        thread.start();
        runnableThread.start();

        try {

            thread.join();
            runnableThread.join();

        } catch (InterruptedException e) {

            e.printStackTrace();
        }

        System.out.println(
                "Demo Completed"
        );
    }
}