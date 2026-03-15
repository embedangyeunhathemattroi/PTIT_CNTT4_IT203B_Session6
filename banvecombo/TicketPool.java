package banvecombo;

import java.util.*;

public class TicketPool {
    private String roomName; // ten phong chieu
    private Queue<String> tickets; // hang doi chua cac ve

    // constructor tao kho ve
    public TicketPool(String roomName, int totalTickets) {
        this.roomName = roomName;
        tickets = new LinkedList<>();

        for (int i = 0; i < totalTickets; i++) {
            tickets.add(roomName + "-" + String.format("%03d", i));

        }
    }

    // lay 1 ve khoi kho
    public String takeTicket() {
        return tickets.poll();
    }

    // tra lai ve vao kho( khi giao dich that bai)
    public void returnTicket(String ticket) {
        if (ticket != null) {
            tickets.add(ticket);

        }
    }

    // kiem tra con ve hay ko
    public boolean hasTicket() {
        return !tickets.isEmpty();
    }

    // lay ten phong
    public String getRoomName() {
        return roomName;
    }

}
