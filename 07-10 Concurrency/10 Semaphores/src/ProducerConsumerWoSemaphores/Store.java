package ProducerConsumerWoSemaphores;

import java.util.ArrayList;
import java.util.List;

public class Store {

    private int maxSize;                                         // capacity
    private List<Object> items;                                  // ArrayList is NOT thread-safe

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

    public void addItem(Object item) {                           // FIX 1: make it `public synchronized void addItem` -> one thread at a time
        if (this.items.size() < maxSize) {                       // CHECK: is there space? (size = 2, max = 3 -> yes)
            // RACE: another producer can run here, also see 2 < 3, and both add -> size 4, over the limit
            items.add(item);                                     // ACT: add (check-then-act is not atomic)
            System.out.println("Producer has added an item. Size of items: " + items.size());
        }
        // else: store full -> item silently dropped (no waiting). FIX 2: wait() / notifyAll(), or semaphores (next demo)
    }

    public void removeItem() {                                   // same problem on the consumer side
        if (items.size() > 0) {                                  // CHECK: two consumers can both see 1 item...
            items.remove(items.size() - 1);                      // ACT: ...and both remove -> wrong size or IndexOutOfBoundsException
            System.out.println("Consumer has consume. Size of items: " + items.size());
        }
        // else: store empty -> nothing consumed, the consumer just moves on
        // synchronized fixes the race but is slower (threads wait in line) and still gives no waiting for space/items
    }
}
