package payment;

import java.util.Optional;

// record = immutable data class (Java 16+)
public record SettlementReport(double totalSettled, int settledCount, Optional<Transaction> highestTransaction) { }
