package poll;


import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class PollService {
    private final WorkerLimiter limiter;
    private final VoteTally tally;

    public PollService(WorkerLimiter limiter, VoteTally tally) {
        this.limiter = limiter;
        this.tally = tally;
    }

    public int tallyAll(BallotBox<Vote> box) {
        int cores = Runtime.getRuntime().availableProcessors();
        ExecutorService pool = Executors.newFixedThreadPool(cores);
        List<List<Vote>> chunks = box.split(cores);
        List<Future<Integer>> futures = new ArrayList<>(chunks.size());

        try {
            for (List<Vote> chunk : chunks) {
                Callable<Integer> task = () -> {
                    int counted = 0;
                    for (Vote vote : chunk) {
                        try {
                            limiter.process(vote);
                        } catch (TallyException e) {
                            throw new IllegalStateException("Could not process vote " + vote.getVoteId(), e);
                        }
                        tally.countOne();
                        counted++;
                    }
                    return counted;
                };
                futures.add(pool.submit(task));
            }

            for (Future<Integer> future : futures) {
                future.get();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Vote tallying was interrupted", e);
        } catch (ExecutionException e) {
            throw new IllegalStateException("A vote tally task failed", e.getCause());
        } finally {
            pool.shutdown();
        }
        return tally.getTotalVotes();
    }

    public int sumCounts(List<? extends Number> counts) {
        return counts.stream()
                .mapToInt(Number::intValue)
                .sum();
    }
}
