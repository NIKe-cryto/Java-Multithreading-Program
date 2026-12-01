package blc;

public class Waiter extends Thread {

	private Resrturant resrturant;
	private String orderName;

	public Waiter(Resrturant resrturant) {
		super();
		this.resrturant = resrturant;
	}

	public void acceptOrder(String orderName) {
		this.orderName = orderName;
	}

	@Override
	public void run() {
		resrturant.placeOrder(orderName);

	}

}
