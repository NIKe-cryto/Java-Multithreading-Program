package blc;

public class Resrturant {

	private String name;
	private String order;
	private boolean isOrderReady = false;

	public Resrturant(String name) {
		IO.println("Welcome to " + name + " Restaurant!!!");
		this.name = name;

	}

	public synchronized void placeOrder(String orderName) {

		IO.println("Waiter: Placed order for " + orderName);
		this.order = orderName;

		while (!isOrderReady) {
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

		IO.println("Waiter: Serving the " + order);
	}

	public synchronized void prepareOrder() {

		try {
			IO.println("Chef: Preparing " + order);
			Thread.sleep(3000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
		IO.println("Chef: " + order + " is ready!");
		isOrderReady = true;
		notify();
	}

	public String getRestaurantName() {
		return name;
	}
}
