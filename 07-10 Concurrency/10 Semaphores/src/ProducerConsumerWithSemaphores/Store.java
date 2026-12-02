package ProducerConsumerWithSemaphores;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Store {

    private int maxSize;
    private List<Object> items;                                  // ArrayList is not thread-safe
    private Lock lock = new ReentrantLock();                     // semaphores say WHETHER you may enter; the lock makes it ONE AT A TIME

    public Store(int maxSize) {
        this.maxSize = maxSize;
        this.items = new ArrayList<>(maxSize);
    }

    public int getMaxSize() {
        return maxSize;
    }

    public void setMaxSize(int maxSize) {
        this.maxSize = maxSize;
    }

    public List<Object> getItems() {
        return items;
    }

    public void setItems(List<Object> items) {
        this.items = items;
    }

    public void addItem(Object item) {                           // no size check needed: the semaphore already guaranteed a free slot
        lock.lock();                                             // several producers can hold permits at once -> lock protects the list
        try {
            items.add(item);
            System.out.println("Producer has added an item. Size of items: " + items.size());
        } finally {
            lock.unlock();                                       // in finally so the lock is freed even if add() throws
        }
    }

    public void removeItem() {                                   // the semaphore already guaranteed at least one item
        lock.lock();
        try {
            items.remove(items.size() - 1);                      // remove the last item
            System.out.println("Consumer has consumed an item. Size of items: " + items.size());
        } finally {
            lock.unlock();
        }
    }
}
