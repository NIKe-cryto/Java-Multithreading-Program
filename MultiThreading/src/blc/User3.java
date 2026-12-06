
package blc;

public class User3 extends Thread {

    private FizzBuzz fb;

    public User3(FizzBuzz fb) {
        this.fb = fb;
    }

    @Override
    public void run() {
        fb.fizzBuzz();
    }
}
