
package MultiThreadingBlc;

public class Passenger extends Thread {

    private RailwayReservation reservation;
    private int ticket;

    public Passenger(RailwayReservation reservation,int ticket, String name) {

        super(name);
        this.reservation = reservation;
        this.ticket = ticket;
    }

    @Override
    public void run() {

        reservation.booking(ticket, getName());

    }
}
