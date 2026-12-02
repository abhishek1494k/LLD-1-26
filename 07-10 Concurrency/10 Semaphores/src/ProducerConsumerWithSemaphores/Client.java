package ProducerConsumerWithSemaphores;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

// Class demo (the FIX): two semaphores make producers wait when full and consumers wait when empty
public class Client {

    public static void main(String[] args) {
        Store store = new Store(5);                              // capacity 5
        Semaphore producerSema = new Semaphore(store.getMaxSize());   // permits ("sticks") = EMPTY slots -> starts at 5
        Semaphore consumerSema = new Semaphore(0);               // permits = ITEMS -> starts at 0, so consumers wait at first
        // the sticks move in a circle: producer jar -> (item added) -> consumer jar -> (item removed) -> producer jar
        // total sticks in both jars is always 5 -> the store never goes above 5 or below 0

        ExecutorService ex = Executors.newCachedThreadPool();    // cached pool: one thread per task here (20 tasks)

        for (int i = 0; i < 10; i++) {                           // 10 producers
            Producer p = new Producer(store, producerSema, consumerSema);   // every task shares the same store and semaphores
            ex.execute(p);
        }

        for (int i = 0; i < 10; i++) {                           // 10 consumers
            Consumer c = new Consumer(store, producerSema, consumerSema);
            ex.execute(c);
        }

        ex.shutdown();                                           // no new tasks; but the tasks loop forever -> stop the program from the IDE
    }
}
