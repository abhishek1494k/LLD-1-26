package ProducerConsumerWoSemaphores;

public class Producer implements Runnable {

    private Store store;                                         // the SAME store object is shared by every producer and consumer

    public Producer(Store store) {
        this.store = store;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {                          // tries to add 10 items
            store.addItem(i);                                    // if the store is full the item is just dropped (no waiting)
        }
    }
}
