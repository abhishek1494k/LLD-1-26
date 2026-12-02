package synchronization;

import java.util.concurrent.Callable;
import java.util.concurrent.locks.Lock;

public class Adder implements Callable<Void> {                   // Callable<Void> = task with no real result (call() returns null)
    private final Value value;                                   // shared with Subtractor
    private final Lock lock;                                     // must be the SAME lock object Subtractor uses

    public Adder(Value value, Lock lock) {
        this.value = value;
        this.lock = lock;
    }

    @Override
    public Void call() {
        for (int i = 1; i <= 100; i++) {
            // OPTION 1: built-in synchronized (active)
            synchronized (value) {                               // take the lock on the value object; Subtractor waits meanwhile
                value.setX(value.getX() + i);                    // read-modify-write = critical section; without the lock updates get lost
            }                                                    // lock released automatically here (even on an exception)

            /* OPTION 2: explicit Lock (comment out Option 1 to try this)
            lock.lock();                                         // take the lock
            try {
                value.setX(value.getX() + i);
            } finally {
                lock.unlock();                                   // always in finally, or the other thread waits forever
            }
            */
        }
        return null;                                             // Void tasks must still return null
    }
}
