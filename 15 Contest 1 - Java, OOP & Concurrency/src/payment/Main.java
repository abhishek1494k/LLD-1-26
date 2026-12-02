package payment;

import java.util.ArrayList;
import java.util.List;

// Task 5 (PaymentController) is a Spring REST class given by the contest; not needed to run this.
public class Main {
    public static void main(String[] args) {
        List<Transaction> txns = new ArrayList<>();
        for (int i = 1; i <= 100; i++) txns.add(new Transaction(i));   // 1 + 2 + ... + 100 = 5050

        BankGateway gateway = new BankGateway(3);
        PaymentBatchProcessor processor = new PaymentBatchProcessor(gateway, new SettlementAccumulator());

        SettlementReport report = processor.processBatch(new Batch<>(txns));
        System.out.println("Total settled: " + report.totalSettled());      // 5050.0
        System.out.println("Settled count: " + report.settledCount());      // 100
        System.out.println("Highest: " + report.highestTransaction().orElse(null));
        System.out.println("Peak connections: " + gateway.getPeakConnections() + " (limit " + gateway.getMaxConnections() + ")");
        System.out.println("Original still PENDING: " + txns.get(0));

        try { new Transaction(-10); }
        catch (InvalidTransactionException e) { System.out.println("Caught: " + e.getMessage()); }

        System.out.println("Chunks of 10 into 3: " + new Batch<>(List.of(1,2,3,4,5,6,7,8,9,10)).getChunks(3));
    }
}
