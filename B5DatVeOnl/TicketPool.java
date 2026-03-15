package B5DatVeOnl;

import java.util.*;

public class TicketPool {

    private String roomName;
    private List<Ticket> tickets = new ArrayList<>();

    public TicketPool(String roomName, int total) {

        this.roomName = roomName;

        for (int i = 1; i <= total; i++) {
            tickets.add(new Ticket(
                    roomName + "-" + String.format("%03d", i),
                    roomName));
        }
    }

    // giữ vé
    public synchronized Ticket holdTicket(boolean vip) {

        for (Ticket t : tickets) {

            if (!t.isSold && !t.isHeld) {

                t.isHeld = true;
                t.isVIP = vip;

                t.holdExpiryTime = System.currentTimeMillis() + 5000;

                System.out.println(
                        "Đã giữ vé " + t.ticketId + (vip ? " (VIP)" : "") + ". Thanh toán trong 5s");

                return t;
            }
        }

        return null;
    }

    public synchronized void sellHeldTicket(Ticket t, String counter) {

        if (t != null && t.isHeld && !t.isSold) {

            t.isHeld = false;
            t.isSold = true;

            System.out.println(counter + ": Thanh toán thành công " + t.ticketId);
        }
    }

    public synchronized void releaseExpiredTickets() {

        long now = System.currentTimeMillis();

        for (Ticket t : tickets) {

            if (t.isHeld && !t.isSold && now > t.holdExpiryTime) {

                t.isHeld = false;

                System.out.println("TimeoutManager: Vé " + t.ticketId + " hết hạn giữ, trả lại kho");
            }
        }
    }
}