import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Food Processing and Consumption - Producer / Consumer
 *
 * A warehouse (Store) can hold only ONE food item at a time.
 *   - Producer waits when the store already has an item  (available == true)
 *   - Consumer waits when the store is empty             (available == false)
 *   - After putting an item, the producer calls notifyAll() to wake the consumer
 *   - After taking an item, the consumer calls notifyAll() to wake the producer
 *
 * The producer produces 10 items in a row and the consumer takes 10 items in a row.
 */
public class ProducerConsumerDemo {

    public static void main(String[] args) throws InterruptedException {
        Store store = new Store();

        Consumer consumerTask = new Consumer(store);
        Thread producer = new Thread(new Producer(store), "Producer");
        Thread consumer = new Thread(consumerTask, "Consumer");

        producer.start();
        consumer.start();
        producer.join();
        consumer.join();

        // Self-check: every item must be consumed exactly once, with no lost, duplicated
        // or overwritten item, and nothing may be taken from an empty store.
        List<Integer> taken = consumerTask.getTaken();
        boolean ok = taken.size() == Consumer.TOTAL;
        for (int i = 0; ok && i < taken.size(); i++) {
            ok = taken.get(i) == i + 1;
        }
        System.out.println("Consumed sequence : " + taken);
        System.out.println("Check: 10 items produced and consumed exactly once -> " + (ok ? "PASS" : "FAIL"));
    }
}

/** Warehouse that can store only one item at a time */
class Store {
    private int product;
    private boolean available = false;   // true: an item is waiting to be taken

    /** Called by the producer: put one item into the store; wait while the store is full */
    public synchronized void put(int value) {
        while (available) {              // store is full -> release the lock and wait
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        product = value;
        available = true;
        System.out.println(Thread.currentThread().getName() + " put : " + product);
        notifyAll();                     // wake up the waiting consumer
    }

    /** Called by the consumer: take one item from the store; wait while the store is empty */
    public synchronized int get() {
        while (!available) {             // store is empty -> release the lock and wait
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return -1;               // -1 only happens on interrupt; produced values are 1..10
            }
        }
        int value = product;
        available = false;
        System.out.println(Thread.currentThread().getName() + " got : " + value);
        notifyAll();                     // wake up the waiting producer
        return value;
    }
}

/** Producer: produces 10 food items one by one */
class Producer implements Runnable {
    static final int TOTAL = 10;
    private final Store store;

    Producer(Store store) {
        this.store = store;
    }

    @Override
    public void run() {
        for (int i = 1; i <= TOTAL; i++) {
            store.put(i);
            try {
                Thread.sleep((long) (Math.random() * 50));   // simulate processing time
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        System.out.println(Thread.currentThread().getName() + " finished, produced " + TOTAL + " items");
    }
}

/** Consumer: takes 10 food items one by one */
class Consumer implements Runnable {
    static final int TOTAL = 10;
    private final Store store;
    private final List<Integer> taken = new ArrayList<>();

    Consumer(Store store) {
        this.store = store;
    }

    @Override
    public void run() {
        for (int i = 0; i < TOTAL; i++) {
            int value = store.get();
            if (value == -1) {
                return;                  // interrupted while waiting
            }
            taken.add(value);
            try {
                Thread.sleep((long) (Math.random() * 50));   // simulate consumption time
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        System.out.println(Thread.currentThread().getName() + " finished, consumed " + taken.size() + " items");
    }

    List<Integer> getTaken() {
        return Collections.unmodifiableList(new ArrayList<>(taken));
    }
}
