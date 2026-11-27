package blc;

public class Car implements Runnable {

	String carName;
	PetrolPump petrolpump;

	public Car(String carName, PetrolPump petrolpump) {
		this.carName = carName;
		this.petrolpump = petrolpump;
	}

	@Override
	public void run() {
		petrolpump.refillingCar(carName);

	}

}
