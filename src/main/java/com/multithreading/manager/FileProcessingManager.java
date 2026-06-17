package com.multithreading.manager;

import com.multithreading.tasks.FileProcessorTask;
import com.multithreading.util.FileUtil;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class FileProcessingManager {

    private ExecutorService executor;

    public FileProcessingManager(int threads) {

        executor =
                Executors.newFixedThreadPool(threads);
    }

    public void processDirectory(String path) {

        try {

            List<File> files =
                    FileUtil.getTextFiles(path);

            if(files.isEmpty()) {

                System.out.println(
                        "No txt files found!");
                return;
            }

            AtomicInteger counter =
                    new AtomicInteger();

            for(File file : files) {

                Future<Map<String,Object>> future =
                        executor.submit(
                                new FileProcessorTask(
                                        file,
                                        counter));

                Map<String,Object> result =
                        future.get();

                System.out.println(
                        "\nFile : " +
                                result.get("file"));

                System.out.println(
                        "Lines : " +
                                result.get("lines"));

                System.out.println(
                        "Words : " +
                                result.get("words"));

                System.out.println(
                        "Thread : " +
                                result.get("thread"));
            }

            System.out.println(
                    "\nTotal Processed : "
                            + counter.get());

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    public void shutdown() {

        executor.shutdown();
    }
}