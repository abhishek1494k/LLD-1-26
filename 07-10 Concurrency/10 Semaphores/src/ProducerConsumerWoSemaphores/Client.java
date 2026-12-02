package ProducerConsumerWoSemaphores;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// Class demo (the PROBLEM): producers and consumers share a store with no waiting and no locking
public class Client {

    public static void main(String[] args) {
        Store store = new Store(10);                             // store can hold at most 10 items

        ExecutorService ex = Executors.newFixedThreadPool(4);    // 4 threads -> all 4 tasks run at the same time
        ex.submit(new Producer(store));                          // 2 producers x 10 items = 20 items offered
        ex.submit(new Producer(store));
        ex.submit(new Consumer(store));                          // 2 consumers x 10 items = 20 items wanted
        ex.submit(new Consumer(store));
        ex.shutdown();                                           // program exits after these 4 tasks finish
        // watch the printed sizes: items get dropped when full, consumers skip when empty, and sizes can look wrong
    }
}
