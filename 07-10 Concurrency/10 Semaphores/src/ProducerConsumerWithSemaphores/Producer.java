package ProducerConsumerWithSemaphores;

import java.util.concurrent.Semaphore;

public class Producer implements Runnable {

    private Store store;
    private Semaphore producerSema;                              // counts empty slots
    private Semaphore consumerSema;                              // counts items

    public Producer(Store store, Semaphore producerSema, Semaphore consumerSema) {
        this.store = store;
        this.producerSema = producerSema;
        this.consumerSema = consumerSema;
    }

    @Override
    public void run() {
        try {
            while (true) {                                       // produce forever
                producerSema.acquire();                          // take an empty-slot permit; if the store is full, WAIT here
                store.addItem(new Object());                     // new Object() = dummy item
                consumerSema.release();                          // only AFTER adding: tell consumers one more item exists
            }
        } catch (InterruptedException e) {                       // acquire() can be interrupted (e.g. shutdownNow())
            Thread.currentThread().interrupt();                  // keep the interrupt flag and leave the loop
        }
    }
}
