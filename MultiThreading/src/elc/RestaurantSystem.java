package elc;

import blc.Chef;
import blc.Resrturant;
import blc.Waiter;

public class RestaurantSystem {

	public static void main(String[] args) {

		Resrturant resrturant = new Resrturant(IO.readln("Enter the Resturent Name: "));

		Waiter w = new Waiter(resrturant);
		Chef c = new Chef(resrturant);

		w.acceptOrder(IO.readln("Place Order: "));

		w.start();
		c.start();
	}
}
