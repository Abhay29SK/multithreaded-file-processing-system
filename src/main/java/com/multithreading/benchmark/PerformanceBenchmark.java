package com.multithreading.benchmark;

public class PerformanceBenchmark {

    public void runBenchmark() {

        System.out.println(
                "\n===== BENCHMARK =====");

        long start =
                System.currentTimeMillis();

        for(int i=0;i<1000000;i++) {

            Math.sqrt(i);
        }

        long end =
                System.currentTimeMillis();

        System.out.println(
                "Execution Time : "
                        + (end-start)
                        + " ms");
    }
}