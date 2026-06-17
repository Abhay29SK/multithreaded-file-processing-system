package com.multithreading.patterns;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class ProducerConsumerExample {

    private final BlockingQueue<String> queue =
            new LinkedBlockingQueue<>();

    class Producer implements Runnable {

        @Override
        public void run() {

            try {

                for(int i=1;i<=5;i++) {

                    String file =
                            "file" + i + ".txt";

                    queue.put(file);

                    System.out.println(
                            "Produced : " + file);

                    Thread.sleep(100);
                }

                queue.put("END");

            } catch(Exception e) {

                e.printStackTrace();
            }
        }
    }

    class Consumer implements Runnable {

        @Override
        public void run() {

            try {

                while(true) {

                    String file =
                            queue.take();

                    if(file.equals("END")) {

                        break;
                    }

                    System.out.println(
                            "Consumed : " + file);

                    Thread.sleep(200);
                }

            } catch(Exception e) {

                e.printStackTrace();
            }
        }
    }

    public void startExample() {

        Thread producer =
                new Thread(new Producer());

        Thread consumer =
                new Thread(new Consumer());

        producer.start();
        consumer.start();
    }
}