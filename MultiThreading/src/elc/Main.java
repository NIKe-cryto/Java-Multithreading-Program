package elc;

import blc.SharedClass;
import blc.Thread1;
import blc.Thread2;
import blc.Thread3;
import blc.Thread4;

public class Main {
    public static void main(String args[]) {

        int limit = Integer.parseInt(IO.readln("Enter Range Number: ").trim());

        SharedClass sc = new SharedClass(1, limit);

        Thread1 t1 = new Thread1(sc);
        Thread2 t2 = new Thread2(sc);
        Thread3 t3 = new Thread3(sc);
        Thread4 t4 = new Thread4(sc);

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}