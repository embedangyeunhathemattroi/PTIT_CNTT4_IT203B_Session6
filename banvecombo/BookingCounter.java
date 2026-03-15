
package banvecombo;

public class BookingCounter extends Thread {

    private String counterName; // tên quầy bán vé
    private TicketPool roomA;
    private TicketPool roomB;

    private boolean lockAFirst;
    // true -> khóa A trước
    // false -> khóa B trước

    public BookingCounter(String counterName,
            TicketPool roomA,
            TicketPool roomB,
            boolean lockAFirst) {

        this.counterName = counterName;
        this.roomA = roomA;
        this.roomB = roomB;
        this.lockAFirst = lockAFirst;
    }

    // Khi thread chạy sẽ gọi sellCombo
    public void run() {
        sellCombo();
    }

    // Phương thức bán vé combo
    public void sellCombo() {

        // Trường hợp quầy khóa phòng A trước
        if (lockAFirst) {

            synchronized (roomA) { // khóa tài nguyên roomA

                String ticketA = roomA.takeTicket(); // lấy vé A
                System.out.println(counterName + " đã lấy vé " + ticketA);

                try {
                    Thread.sleep(100);
                    // sleep để mô phỏng xử lý -> dễ tạo deadlock
                } catch (Exception e) {
                }

                synchronized (roomB) { // tiếp tục khóa roomB

                    String ticketB = roomB.takeTicket();

                    if (ticketA != null && ticketB != null) {
                        System.out.println(counterName +
                                " bán combo: " + ticketA + " & " + ticketB);
                    }
                }
            }

        } else {

            // Trường hợp quầy khóa phòng B trước
            synchronized (roomB) {

                String ticketB = roomB.takeTicket();
                System.out.println(counterName + " đã lấy vé " + ticketB);

                try {
                    Thread.sleep(100);
                } catch (Exception e) {
                }

                synchronized (roomA) {

                    String ticketA = roomA.takeTicket();

                    if (ticketA != null && ticketB != null) {
                        System.out.println(counterName +
                                " bán combo: " + ticketA + " & " + ticketB);
                    }
                }
            }
        }
    }
}