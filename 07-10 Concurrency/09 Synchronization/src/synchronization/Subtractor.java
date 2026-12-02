package synchronization;

import java.util.concurrent.Callable;
import java.util.concurrent.locks.Lock;

public class Subtractor implements Callable<Void> {              // mirror of Adder: subtracts 1..100
    private final Value value;
    private final Lock lock;

    public Subtractor(Value value, Lock lock) {
        this.value = value;
        this.lock = lock;
    }

    @Override
    public Void call() {
        for (int i = 1; i <= 100; i++) {
            // OPTION 1: built-in synchronized (active)
            synchronized (value) {                               // SAME monitor (value) as Adder -> their updates never overlap
                value.setX(value.getX() - i);
            }

            /* OPTION 2: explicit Lock (comment out Option 1 to try this)
            lock.lock();
            try {
                value.setX(value.getX() - i);
            } finally {
                lock.unlock();
            }
            */
        }
        return null;
    }
}
