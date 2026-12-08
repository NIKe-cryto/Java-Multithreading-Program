
package blc;

public class Consumer extends Thread {

    private SharedBuffer buffer;

    public Consumer(SharedBuffer buffer, String name) {

        super(name);

        this.buffer = buffer;
    }

    @Override
    public void run() {

        try {

            for (int i = 0; i < 5; i++) {

                buffer.consume(getName());
            }

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(getName() + " interrupted.");
        }
    }
}
