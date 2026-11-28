package blc;

public class DoseBooking {

	private boolean booked;

	public DoseBooking(boolean booked) {
		super();
		this.booked = booked;
	}

	public boolean isBooked() {
		return booked;
	}

	public void setBooked(boolean booked) {
		this.booked = booked;
	}

	public synchronized void bookDose() {

		if (isDoseBooked()) {
			throw new RuntimeException("Dose already booked.");
		} else {
			booked = true;
		}

	}

	public boolean isDoseBooked() {
		return booked;
	}
}
