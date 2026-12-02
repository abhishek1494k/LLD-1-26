package payment;

import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;

public class BankGateway {
    private final Semaphore permits;
    private final int maxConnections;

    // Only to PROVE the limit is never crossed
    private final AtomicInteger current = new AtomicInteger(0);
    private final AtomicInteger peak = new AtomicInteger(0);

    public BankGateway(int maxConnections) {
        this.maxConnections = maxConnections;
        this.permits = new Semaphore(maxConnections);
    }

    public Transaction settle(Transaction txn) throws GatewayException {
        try {
            permits.acquire();                 // blocks if all permits are taken
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new GatewayException("Interrupted while waiting for a permit", e);
            // no permit was taken, so nothing to release here
        }
        try {
            peak.accumulateAndGet(current.incrementAndGet(), Math::max);
            Thread.sleep(10);                  // pretend to call the bank
            return txn.settle();               // new settled copy
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new GatewayException("Settlement interrupted for " + txn.getTransactionId(), e);
        } finally {
            current.decrementAndGet();
            permits.release();                 // ALWAYS give the permit back
        }
    }

    public int getMaxConnections() { return maxConnections; }
    public int getPeakConnections() { return peak.get(); }
}
