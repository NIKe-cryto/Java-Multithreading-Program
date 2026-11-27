package elc;

import blc.Car;
import blc.PetrolPump;

public class PetrolPumpSimulation {
	public static void main(String args[]) {
		PetrolPump pp = new PetrolPump();

		int size = Integer.parseInt(IO.readln("Enter the car size."));

		Car c[] = new Car[size];

		for (int i = 0; i < size; i++)
		{
			String carName = IO.readln("Enter Car name: ");

			c[i] = new Car(carName, pp);

		}

		Thread[] t = new Thread[c.length];

		for (int i = 0; i < size; i++) {
			t[i]=new Thread(c[i]);
		}
		
		
		for (int i = 0; i < size; i++) {
			t[i].start();
		}
	}

}
