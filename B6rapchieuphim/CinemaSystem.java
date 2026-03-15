package B6rapchieuphim;

import java.util.*;
import java.util.concurrent.*;

public class CinemaSystem {

    List<TicketPool> rooms = new ArrayList<>();
    List<BookingCounter> counters = new ArrayList<>();

    ExecutorService executor;

    boolean running = false;

    public void start(int roomCount, int tickets, int counterCount) {

        rooms.clear();
        counters.clear();

        for (int i = 0; i < roomCount; i++) {

            char room = (char) ('A' + i);

            rooms.add(new TicketPool(
                    String.valueOf(room), tickets));
        }

        executor = Executors.newFixedThreadPool(counterCount);

        for (int i = 1; i <= counterCount; i++) {

            BookingCounter c = new BookingCounter("Quầy " + i, rooms);

            counters.add(c);

            executor.execute(c);
        }

        running = true;

        System.out.println(
                "Đã khởi tạo hệ thống với "
                        + roomCount + " phòng.");
    }

    public void pause() {

        for (BookingCounter c : counters)
            c.stop();

        running = false;

        System.out.println("Đã tạm dừng mô phỏng.");
    }

    public void stats() {

        System.out.println("\n=== THỐNG KÊ ===");

        for (TicketPool p : rooms) {

            System.out.println(
                    "Phòng " + p.room +
                            ": Đã bán " + p.soldCount() +
                            "/" + p.total() + " vé");
        }
    }

    public void shutdown() {

        executor.shutdownNow();

        System.out.println("Đã dừng hệ thống.");
    }
}