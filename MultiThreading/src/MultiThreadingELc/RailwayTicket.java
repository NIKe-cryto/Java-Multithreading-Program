package MultiThreadingELc;

import MultiThreadingBlc.RailwayReservation;
import MultiThreadingBlc.Passenger;

public class RailwayTicket {

    public static void main(String[] args) {

        RailwayReservation reservation =new RailwayReservation();

        for (int i = 1; i <= 10; i++) {

            int tickets = (int)(Math.random() * 5) + 1;

            Passenger p = new Passenger(reservation, tickets,"Passenger-" + i);

            p.start();
        }

    }
}
