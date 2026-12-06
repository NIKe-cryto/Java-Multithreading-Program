
package blc;

public class FizzBuzz {

    private int num;
    private int currentNumber = 1;

    public FizzBuzz(int num) {
        this.num = num;
    }

    // User1: Fizz
    public synchronized void fizz() {

        try {
            while (currentNumber <= num) {

                while (currentNumber <= num &&
                       (currentNumber % 3 != 0 ||
                        currentNumber % 5 == 0)) {
                    wait();
                }

                if (currentNumber > num) {
                    notifyAll();
                    return;
                }

                IO.println("Fizz");

                currentNumber++;
                notifyAll();
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            notifyAll();
        }
    }

    // User2: Buzz
    public synchronized void buzz() {

        try {
            while (currentNumber <= num) {

                while (currentNumber <= num &&
                       (currentNumber % 5 != 0 ||
                        currentNumber % 3 == 0)) {
                    wait();
                }

                if (currentNumber > num) {
                    notifyAll();
                    return;
                }

                IO.println("Buzz");

                currentNumber++;
                notifyAll();
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            notifyAll();
        }
    }

    // User3: FizzBuzz
    public synchronized void fizzBuzz() {

        try {
            while (currentNumber <= num) {

                while (currentNumber <= num &&
                       (currentNumber % 3 != 0 ||
                        currentNumber % 5 != 0)) {
                    wait();
                }

                if (currentNumber > num) {
                    notifyAll();
                    return;
                }

                IO.println("FizzBuzz");

                currentNumber++;
                notifyAll();
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            notifyAll();
        }
    }

    // User4: Number
    public synchronized void number() {

        try {
            while (currentNumber <= num) {

                while (currentNumber <= num &&
                       (currentNumber % 3 == 0 ||
                        currentNumber % 5 == 0)) {
                    wait();
                }

                if (currentNumber > num) {
                    notifyAll();
                    return;
                }

                IO.println(currentNumber);

                currentNumber++;
                notifyAll();
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            notifyAll();
        }
    }
}
