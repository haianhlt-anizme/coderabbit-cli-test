import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
	// shared
    static AtomicInteger counter = new AtomicInteger(0);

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
        for (int i = 0; i < 10000; i++) {
            counter.incrementAndGet();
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

        t1.join();
        t2.join();

        System.out.println("Final counter: " + counter.get());
    }
}
