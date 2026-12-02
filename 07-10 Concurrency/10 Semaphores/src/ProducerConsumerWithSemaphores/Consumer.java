package ProducerConsumerWithSemaphores;

import java.util.concurrent.Semaphore;

public class  Consumer implements Runnable {

    private Store store;
    private Semaphore producerSema;                              // counts empty slots
    private Semaphore consumerSema;                              // counts items

    public Consumer(Store store, Semaphore producerSema, Semaphore consumerSema) {
        this.store = store;
        this.producerSema = producerSema;
        this.consumerSema = consumerSema;
    }

    @Override
    public void run() {
        try {
            while (true) {                                       // consume forever
                consumerSema.acquire();                          // take an item permit; if the store is empty, WAIT here
                store.removeItem();
                producerSema.release();                          // only AFTER removing: one more empty slot for producers
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
