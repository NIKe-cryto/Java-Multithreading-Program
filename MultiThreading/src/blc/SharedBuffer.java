
package blc;

import java.util.ArrayList;

public class SharedBuffer {

    private ArrayList<Integer> buffer = new ArrayList<>();

    private final int capacity = 5;

    // Producer method
    public synchronized void produce(int item, String name)
            throws InterruptedException {

        while (buffer.size() == capacity) {

            System.out.println(name + " is waiting. Buffer is FULL.");

            wait();
        }

        buffer.add(item);

        System.out.println(name + " produced: " + item);

        notifyAll();
    }

    // Consumer method
    public synchronized int consume(String name)
            throws InterruptedException {

        while (buffer.isEmpty()) {

            System.out.println(name + " is waiting. Buffer is EMPTY.");

            wait();
        }

        int item = buffer.remove(0);

        System.out.println(name + " consumed: " + item);

        notifyAll();

        return item;
    }
}
