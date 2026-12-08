
package blc;

public class Producer extends Thread {

    private SharedBuffer buffer;

    private int startNumber;

    public Producer(SharedBuffer buffer, int startNumber, String name) {

        super(name);

        this.buffer = buffer;

        this.startNumber = startNumber;
    }

    @Override
    public void run() {

        try {

            for (int i = 0; i < 5; i++) {

                int item = startNumber + i;

                buffer.produce(item, getName());
            }

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(getName() + " interrupted.");
        }
    }
}
