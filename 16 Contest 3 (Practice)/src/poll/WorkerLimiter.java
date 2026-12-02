package poll;


import java.util.concurrent.Semaphore;

public class WorkerLimiter {
    private final Semaphore semaphore;

    public WorkerLimiter() {
        this(10);
    }

    public WorkerLimiter(int maxConcurrentWorkers) {
        if (maxConcurrentWorkers <= 0) {
            throw new IllegalArgumentException("maxConcurrentWorkers must be greater than zero");
        }
        this.semaphore = new Semaphore(maxConcurrentWorkers);
    }

    public String process(Vote vote) throws TallyException {
        try {
            semaphore.acquire();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new TallyException("Interrupted while waiting for a worker permit", e);
        }

        try {
            Thread.sleep(50);
            return vote.getCandidate();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new TallyException("Interrupted while processing vote", e);
        } finally {
            semaphore.release();
        }
    }
}
