package com.multithreading.tasks;

import java.io.File;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

public class FileProcessorTask implements Callable<Map<String,Object>> {

    private final File file;
    private final AtomicInteger counter;

    public FileProcessorTask(File file, AtomicInteger counter) {
        this.file = file;
        this.counter = counter;
    }

    @Override
    public Map<String,Object> call() {

        Map<String,Object> result = new HashMap<>();

        long start = System.currentTimeMillis();

        try {

            List<String> lines =
                    Files.readAllLines(file.toPath());

            long words = lines.stream()
                    .flatMap(line -> java.util.Arrays.stream(line.split("\\s+")))
                    .filter(word -> !word.isEmpty())
                    .count();

            Thread.sleep(100);

            result.put("file", file.getName());
            result.put("lines", lines.size());
            result.put("words", words);
            result.put("thread",
                    Thread.currentThread().getName());

            result.put("time",
                    System.currentTimeMillis() - start);

            counter.incrementAndGet();

        } catch (Exception e) {
            result.put("error", e.getMessage());
        }

        return result;
    }
}