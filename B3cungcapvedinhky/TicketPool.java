package B3cungcapvedinhky;

import java.util.LinkedList;
import java.util.Queue;

public class TicketPool {

    private String roomName;
    private Queue<Ticket> tickets; // danh sách vé
    private int nextNumber = 1;

    public TicketPool(String roomName, int initialTickets) {

        this.roomName = roomName;
        tickets = new LinkedList<>();
        for (int i = 0; i < initialTickets; i++) {
            tickets.add(new Ticket(roomName + "-" +
                    String.format("%03d", nextNumber++)));
        }
    }

    public synchronized Ticket sellTicket() {

        if (tickets.isEmpty()) {
            return null;
        }

        return tickets.poll();
    }

    // thêm vé mới
    public synchronized void addTickets(int count) {

        for (int i = 0; i < count; i++) {

            tickets.add(new Ticket(roomName + "-" +
                    String.format("%03d", nextNumber++)));
        }

        System.out.println("Nhà cung cấp: Đã thêm "
                + count + " vé vào phòng " + roomName);
    }

    public synchronized int remainingTickets() {
        return tickets.size();
    }
}