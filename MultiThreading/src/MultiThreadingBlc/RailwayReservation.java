
package MultiThreadingBlc;

public class RailwayReservation {

    private int seat = 20;

    public synchronized void booking(int ticket, String passengerName) {

        System.out.println(passengerName +" requested " + ticket + " seats.");

        if (ticket > 0 && seat >= ticket) {

            seat = seat - ticket;

            System.out.println(passengerName +
                    " booking successful!");

            System.out.println("Remaining seats: " + seat);

        } else {

            System.out.println(passengerName +
                    " booking failed!");

            System.out.println("Available seats: " + seat);
        }
    }

    public int getSeat() {
        return seat;
    }
}
