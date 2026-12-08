
package elc;

import blc.Consumer;
import blc.Producer;
import blc.SharedBuffer;

public class ProducerConsumerTest {

    public static void main(String[] args) {

        SharedBuffer buffer = new SharedBuffer();

        // Creating 3 Producers
        Producer p1 = new Producer(buffer, 10, "Producer-1");

        Producer p2 = new Producer(buffer, 20, "Producer-2");

        Producer p3 = new Producer(buffer, 30, "Producer-3");

        // Creating 3 Consumers
        Consumer c1 = new Consumer(buffer, "Consumer-1");

        Consumer c2 = new Consumer(buffer, "Consumer-2");

        Consumer c3 = new Consumer(buffer, "Consumer-3");

        // Starting Producers
        p1.start();

        p2.start();

        p3.start();

        // Starting Consumers
        c1.start();

        c2.start();

        c3.start();

        try {

            // Waiting for all threads to complete

            p1.join();
            p2.join();
            p3.join();

            c1.join();
            c2.join();
            c3.join();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
        }

        System.out.println("\nAll tasks completed successfully.");
    }
}
