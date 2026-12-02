package payment;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class PaymentBatchProcessor {
    private final BankGateway gateway;
    private final SettlementAccumulator accumulator;

    public PaymentBatchProcessor(BankGateway gateway, SettlementAccumulator accumulator) {
        this.gateway = gateway;
        this.accumulator = accumulator;
    }

    public SettlementReport processBatch(Batch<Transaction> batch) {
        int workers = Runtime.getRuntime().availableProcessors();
        ExecutorService executor = Executors.newFixedThreadPool(workers);
        List<Transaction> settled = Collections.synchronizedList(new ArrayList<>());

        // 1. Build one Callable per chunk
        List<Callable<Double>> tasks = new ArrayList<>();
        for (List<Transaction> chunk : batch.getChunks(workers)) {
            tasks.add(() -> {
                double subtotal = 0;
                for (Transaction txn : chunk) {
                    Transaction done = gateway.settle(txn);
                    accumulator.addSettledAmount(done.getAmount());
                    settled.add(done);
                    subtotal += done.getAmount();
                }
                return subtotal;
            });
        }

        // 2. Submit ALL first (so they run in parallel)
        List<Future<Double>> futures = new ArrayList<>();
        for (Callable<Double> task : tasks) futures.add(executor.submit(task));

        // 3. Collect LAST
        List<Double> subtotals = new ArrayList<>();
        try {
            for (Future<Double> f : futures) subtotals.add(f.get());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Interrupted while collecting results");
        } catch (ExecutionException e) {
            System.out.println("A chunk failed: " + e.getCause());
        } finally {
            executor.shutdown();       // always, otherwise the program never ends
        }

        System.out.println("Sum of chunk subtotals: " + aggregateSubtotals(subtotals));

        Optional<Transaction> highest = settled.stream()
                .max(Comparator.comparingDouble(Transaction::getAmount));

        return new SettlementReport(accumulator.getTotalSettled(), accumulator.getSettledCount(), highest);
    }

    // ? extends Number -> accepts List<Double>, List<Integer>, List<Long>...
    public double aggregateSubtotals(List<? extends Number> subtotals) {
        return subtotals.stream().mapToDouble(Number::doubleValue).sum();
    }
}
