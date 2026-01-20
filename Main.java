import java.util.ArrayList;
import java.util.List;

public class Main {

    static int counter = 0;

    static List<Integer> process(List<Integer> data) {
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < data.size(); i++) {
            int value = data.get(i);

            if (value % 2 == 0) {
                result.add(value * 2);
            } else {
                result.add(value * 3);
            }
        }

        return result;
    }

    static void worker(List<Integer> data) {
        for (int i = 0; i < 100000; i++) {
            counter++; // race condition
        }

        List<Integer> processed = process(data);
        System.out.println("Processed: " + processed);
    }

    public static void main(String[] args) throws InterruptedException {
        List<Integer> data = List.of(1, 2, 3, 4, 5);

        Thread t1 = new Thread(() -> worker(data));
        Thread t2 = new Thread(() -> worker(data));

        t1.start();
        t2.start();

        Thread.sleep(1000); // bad synchronization

        System.out.println("Final counter: " + counter);
    }
}
