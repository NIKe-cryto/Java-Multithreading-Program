
package blc;

public class User2 extends Thread {

    private FizzBuzz fb;

    public User2(FizzBuzz fb) {
        this.fb = fb;
    }

    @Override
    public void run() {
        fb.buzz();
    }
}
