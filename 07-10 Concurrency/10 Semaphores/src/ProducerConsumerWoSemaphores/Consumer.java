package ProducerConsumerWoSemaphores;

public class Consumer implements Runnable {

    private Store store;                                         // shared store

    public Consumer(Store store) {
        this.store = store;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {                          // tries to remove 10 items
            store.removeItem();                                  // if the store is empty nothing happens (no waiting)
        }
    }
}
