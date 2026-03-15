package b2thongbaohetve;

import java.util.*;

public class TicketPool {
    private String room;
    private Queue<String> tickets = new LinkedList<>();
    private int nextId = 1;

    public TicketPool(String room, int initial) {
        this.room = room;
        for (int i = 0; i < initial; i++) {
            tickets.add(room + "-" + String.format("%03d", nextId++));
        }
    }

    // bán vé
    public synchronized String sellTicket(String counter) {

        while (tickets.isEmpty()) {
            System.out.println(counter +
                    ": Hết vé phòng " + room + ", đang chờ...");

            try {
                wait(); // thread ngủ và nhả lock
            } catch (Exception e) {
            }
        }
        String ticket = tickets.poll();

        System.out.println(counter + " bán vé " + ticket);

        return ticket;
    }

    // thêm vé mới
    public synchronized void addTickets(int n) {

        for (int i = 0; i < n; i++) {
            tickets.add(room + "-" + String.format("%03d", nextId++));
        }

        System.out.println("Nhà cung cấp: thêm " +
                n + " vé phòng " + room);

        notifyAll(); // đánh thức các quầy đang chờ
    }

}
