package elc;

import blc.DoseBooking;
import blc.User;
import blc.VaccineEligibility;

public class COVID_19 {
	public static void main(String[] args) {
		
		
		User u1=new User("Ram",new VaccineEligibility(20, false),new DoseBooking(true));
		User u2=new User("Syam",new VaccineEligibility(80, true),new DoseBooking(false));
		
		Thread t1 = new Thread() {
			@Override
			public void run() {
				try {
					u1.doseBook();
					IO.println(u1.getName()+" you are book dose");
				} catch (RuntimeException e) {
					System.out.println(u1.getName()+" "+e.getMessage());
				}
			}
		};
		
		Thread t2 = new Thread() {
			@Override
			public void run() {
				try {
					u2.doseBook();
					IO.println(u2.getName()+" you are book dose");
				} catch (RuntimeException e) {
					System.out.println(u2.getName()+" "+e.getMessage());
				}
			}
		};
		
		t1.start();
		t2.start();
        
	}
}
