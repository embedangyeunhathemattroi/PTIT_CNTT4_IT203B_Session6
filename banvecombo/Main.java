package banvecombo;

public class Main {
    public static void main(String[] args) {
        TicketPool roomA = new TicketPool("A", 20);
        TicketPool roomB = new TicketPool("B", 200);
        // Quay 1: kho A truoc roi B
        BookingCounter counter1 = new BookingCounter("Quay 1", roomA, roomB, true);
        // Quay 2 :khoa B truoc roi A
        BookingCounter counter2 = new BookingCounter("Quay 1", roomA, roomB, false);

        counter1.start();
        counter2.start();

    }

}
