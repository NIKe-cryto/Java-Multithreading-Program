package blc;

public class Chef extends Thread{
	
	private Resrturant resrturant;

	public Chef(Resrturant resrturant) {
		super();
		this.resrturant = resrturant;
	}
	
	@Override
	public void run() {
		resrturant.prepareOrder();
	}

}
