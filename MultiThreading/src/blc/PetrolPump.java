package blc;

public class PetrolPump {

	public synchronized void refillingCar(String carName) {
		IO.println(carName + " started refilling...");

		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		IO.println(carName+" completed refilling!.");
	}

}
