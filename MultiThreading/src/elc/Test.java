
package elc;

import blc.FizzBuzz;
import blc.User1;
import blc.User2;
import blc.User3;
import blc.User4;

public class Test {

    public static void main(String[] args) {

        IO.println("Enter the number:");

        int n = Integer.parseInt(IO.readln().trim());

        FizzBuzz fb = new FizzBuzz(n);

        User1 t1 = new User1(fb);
        User2 t2 = new User2(fb);
        User3 t3 = new User3(fb);
        User4 t4 = new User4(fb);

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}
