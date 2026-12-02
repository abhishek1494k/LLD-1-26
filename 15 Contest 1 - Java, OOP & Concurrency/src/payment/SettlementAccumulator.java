package payment;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

// Shared by all worker threads -> every read/write goes through the lock
public class SettlementAccumulator {
    private final Lock lock = new ReentrantLock();
    private double totalSettled = 0;
    private int settledCount = 0;

    public void addSettledAmount(double amount) {
        lock.lock();
        try {
            totalSettled += amount;   // both updates happen together, no lost update
            settledCount++;
        } finally {
            lock.unlock();
        }
    }

    public double getTotalSettled() {
        lock.lock();
        try { return totalSettled; } finally { lock.unlock(); }
    }

    public int getSettledCount() {
        lock.lock();
        try { return settledCount; } finally { lock.unlock(); }
    }
}
