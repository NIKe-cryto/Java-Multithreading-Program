package blc;

public class User {
	private String name;
	private VaccineEligibility eligibility;
	private DoseBooking doseBooking;

	public User(String name, VaccineEligibility eligibility, DoseBooking doseBooking) {
		this.name = name;
		this.eligibility = eligibility;
		this.doseBooking = doseBooking;
	}

	public String getName() {
		return name;

	}

	public boolean isEligible() {
		return eligibility.isEligible();
	}

	public void doseBook() {

		if (!isEligible()) {
			throw new RuntimeException("You are not eligible for the vaccine.");
		}
		
		doseBooking.bookDose();
	}

}
