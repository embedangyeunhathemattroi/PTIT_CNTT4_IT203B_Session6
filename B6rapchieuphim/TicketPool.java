package B6rapchieuphim;

import java.util.*;

public class TicketPool {

    String room;
    List<Ticket> tickets = new ArrayList<>();

    public TicketPool(String room, int total) {

        this.room = room;
        for (int i = 1; i <= total; i++) {
            tickets.add(new Ticket(room + "-" + String.format("%03d", i)));
        }
    }

    public synchronized Ticket sellTicket() {

        for (Ticket t : tickets) {

            if (!t.sold) {
                t.sold = true;
                return t;
            }
        }

        return null;
    }

    public int soldCount() {

        int c = 0;

        for (Ticket t : tickets)
            if (t.sold)
                c++;

        return c;
    }

    public int total() {
        return tickets.size();
    }
}