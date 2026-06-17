package com.multithreading.monitor;

public class ThreadMonitor {

    public static void showThreads() {

        Thread[] threads =
                new Thread[Thread.activeCount()];

        Thread.enumerate(threads);

        System.out.println(
                "\n===== ACTIVE THREADS =====");

        for(Thread thread : threads) {

            if(thread != null) {

                System.out.println(
                        thread.getName()
                                + " : "
                                + thread.getState());
            }
        }
    }
}