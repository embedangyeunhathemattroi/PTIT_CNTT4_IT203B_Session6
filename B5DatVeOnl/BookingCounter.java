package B5DatVeOnl;

import java.util.Random;

public class BookingCounter implements Runnable {

    String name;
    TicketPool[] pools;
    Random rand = new Random();

    public BookingCounter(String name, TicketPool[] pools) {
        this.name = name;
        this.pools = pools;
    }

    public void run() {

        while (true) {
            TicketPool pool = pools[rand.nextInt(pools.length)];
            boolean vip = rand.nextInt(10) < 3;

            Ticket t = pool.holdTicket(vip);

            if (t != null) {
                try {
                    Thread.sleep(3000);
                } catch (Exception e) {
                }

                pool.sellHeldTicket(t, name);
            }

            try {
                Thread.sleep(1000);
            } catch (Exception e) {
            }
        }
    }
}