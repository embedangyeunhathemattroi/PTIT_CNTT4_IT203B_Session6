package B5DatVeOnl;

public class TimeoutManager implements Runnable {

    TicketPool[] pools;

    public TimeoutManager(TicketPool[] pools) {
        this.pools = pools;
    }

    public void run() {

        while (true) {

            for (TicketPool p : pools) {
                p.releaseExpiredTickets();
            }

            try {
                Thread.sleep(1000);
            } catch (Exception e) {
            }
        }
    }
}