package b2TH;

import java.util.*;

public class b2_RandomNameAndHomeTownThread extends Thread {

    private List<String> names;
    private List<String> hometown;

    public b2_RandomNameAndHomeTownThread() {

        names = Arrays.asList(
                "An", "Bình", "Chi", "Dũng", "Hà",
                "Linh", "Nam", "Phương", "Trang", "Tuấn");

        hometown = Arrays.asList(
                "Ha Noi", "Binh Dinh", "Ha Nam", "Thai Nguyen", "Bac Ninh",
                "Hai Phong", "Hai Duong", "Trung Quoc", "Ha Giang", "Tuyen Quang");
    }

    @Override
    public void run() {

        Random random = new Random();

        while (true) {

            int index = random.nextInt(names.size());

            String name = names.get(index);
            String hometowns = hometown.get(index);

            System.out.println("Ten: " + name + " | Que: " + hometowns);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}