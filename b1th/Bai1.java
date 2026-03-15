package b1th;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Bai1 extends Thread {
    List<String> list = Arrays.asList(
            "An", "Bình", "Chi", "Dũng", "Hà",
            "Linh", "Nam", "Phương", "Trang", "Tuấn");

    @Override
    public void run() {

        Random rand = new Random();

        while (true) {

            int index = rand.nextInt(list.size());

            System.out.println("Tên ngẫu nhiên: " + list.get(index));

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }

    }
}