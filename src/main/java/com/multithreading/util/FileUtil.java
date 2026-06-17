package com.multithreading.util;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class FileUtil {

    public static List<File> getTextFiles(String path) {

        List<File> files = new ArrayList<>();

        File folder = new File(path);

        if(folder.exists() && folder.isDirectory()) {

            File[] list = folder.listFiles();

            if(list != null) {

                for(File file : list) {

                    if(file.isFile()
                            && file.getName().endsWith(".txt")) {

                        files.add(file);
                    }
                }
            }
        }

        return files;
    }
}