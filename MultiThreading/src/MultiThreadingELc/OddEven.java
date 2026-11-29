package MultiThreadingELc;

import MultiThreadingBlc.Even;
import MultiThreadingBlc.Odd;

public class OddEven {

	public static void main(String args[]) {
	Odd o=new Odd();
	Even e=new Even();
	o.start();
	e.start();
	}
	
}
