package com.multithreading;

import com.multithreading.benchmark.PerformanceBenchmark;
import com.multithreading.manager.FileProcessingManager;
import com.multithreading.monitor.ThreadMonitor;
import com.multithreading.patterns.ProducerConsumerExample;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while(true) {

            System.out.println(
                    "\n=== MULTITHREADED FILE PROCESSING SYSTEM ===");

            System.out.println("1. Process Directory");
            System.out.println("2. Producer Consumer");
            System.out.println("3. Thread Monitor");
            System.out.println("4. Benchmark");
            System.out.println("5. Exit");

            System.out.print("Choice : ");

            int choice =
                    Integer.parseInt(sc.nextLine());

            switch(choice) {

                case 1 -> {

                    System.out.print(
                            "Directory Path : ");

                    String path =
                            sc.nextLine();

                    FileProcessingManager manager =
                            new FileProcessingManager(4);

                    manager.processDirectory(path);

                    manager.shutdown();
                }

                case 2 -> {

                    ProducerConsumerExample pc =
                            new ProducerConsumerExample();

                    pc.startExample();
                }

                case 3 -> {

                    ThreadMonitor.showThreads();
                }

                case 4 -> {

                    PerformanceBenchmark benchmark =
                            new PerformanceBenchmark();

                    benchmark.runBenchmark();
                }

                case 5 -> {

                    System.out.println("Exiting...");
                    System.exit(0);
                }

                default ->
                        System.out.println(
                                "Invalid Choice");
            }
        }
    }
}