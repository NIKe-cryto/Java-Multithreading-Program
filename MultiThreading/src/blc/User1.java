
package blc;

public class User1 extends Thread {

    private FizzBuzz fb;

    public User1(FizzBuzz fb) {
        this.fb = fb;
    }

    @Override
    public void run() {
        fb.fizz();
    }
}
