package B3cungcapvedinhky;

public class BookingCounter extends Thread {

    private String name;
    private TicketPool pool;
    private int soldCount = 0;

    public BookingCounter(String name, TicketPool pool) {
        this.name = name;
        this.pool = pool;
    }

    public void run() {

        while (true) {

            Ticket t = pool.sellTicket();

            if (t != null) {

                soldCount++;

                System.out.println(name +
                        " đã bán vé " + t.getId());
            }

            try {
                Thread.sleep(500); // mô phỏng thời gian bán
            } catch (Exception e) {
            }
        }
    }

    public int getSoldCount() {
        return soldCount;
    }
}