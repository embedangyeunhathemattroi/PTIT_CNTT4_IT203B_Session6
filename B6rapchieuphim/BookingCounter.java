package B6rapchieuphim;

import java.util.Random;

public class BookingCounter implements Runnable {

    String name;
    List<TicketPool> pools;

    boolean running = true;

    Random rand = new Random();

    public BookingCounter(String name, List<TicketPool> pools) {
        this.name = name;
        this.pools = pools;
    }

    public void stop() {
        running = false;
    }

    public void run() {

        System.out.println(name + " bắt đầu bán vé...");

        while (running) {

            TicketPool pool = pools.get(rand.nextInt(pools.size()));

            Ticket t = pool.sellTicket();

            if (t != null) {

                System.out.println(name +
                        " bán vé " + t.id);
            }

            try {
                Thread.sleep(500);
            } catch (Exception e) {
            }
        }
    }
}