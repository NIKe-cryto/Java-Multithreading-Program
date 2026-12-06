
package blc;

public class User4 extends Thread {

    private FizzBuzz fb;

    public User4(FizzBuzz fb) {
        this.fb = fb;
    }

    @Override
    public void run() {
        fb.number();
    }
}
