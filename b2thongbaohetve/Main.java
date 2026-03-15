package b2thongbaohetve;

public class Main {

    public static void main(String[] args) throws Exception {

        TicketPool roomA = new TicketPool("A", 2);
        TicketPool roomB = new TicketPool("B", 5);

        BookingCounter c1 = new BookingCounter("Quầy 1", roomA);
        BookingCounter c2 = new BookingCounter("Quầy 2", roomB);

        c1.start();
        c2.start();

        // giả lập nhà cung cấp thêm vé sau 5s
        Thread.sleep(5000);

        roomA.addTickets(3);
    }
}