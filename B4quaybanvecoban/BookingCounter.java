package B4quaybanvecoban;

import java.util.Random;

public class BookingCounter implements Runnable {

    private String counterName;
    private TicketPool roomA;
    private TicketPool roomB;
    private int soldCount = 0;

    private Random rand = new Random();

    public BookingCounter(String counterName,
            TicketPool roomA,
            TicketPool roomB) {

        this.counterName = counterName;
        this.roomA = roomA;
        this.roomB = roomB;
    }

    public void run() {

        while (true) {
            if (!roomA.hasAvailableTicket() &&
                    !roomB.hasAvailableTicket()) {

                break;
            }
            int choice = rand.nextInt(2);

            Ticket t = null;

            if (choice == 0) {

                t = roomA.sellTicket();

                if (t != null) {
                    System.out.println(counterName +
                            " đã bán vé " + t.getTicketId());
                }

            } else {

                t = roomB.sellTicket();

                if (t != null) {
                    System.out.println(counterName +
                            " đã bán vé " + t.getTicketId());
                }
            }

            if (t != null) {
                soldCount++;
            }

            try {
                Thread.sleep(200); // mô phỏng thời gian bán
            } catch (Exception e) {
            }
        }

        System.out.println(counterName +
                " bán được: " + soldCount + " vé");
    }

    public int getSoldCount() {
        return soldCount;
    }
}