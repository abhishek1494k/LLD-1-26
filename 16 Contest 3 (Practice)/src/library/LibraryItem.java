package library;


public abstract class LibraryItem implements Returnable {
    private static int itemCounter;

    private final String itemId;
    private int overdueDays;
    private boolean returned;

    protected LibraryItem(int overdueDays) {
        validateOverdueDays(overdueDays);
        this.itemId = "L-" + nextItemNumber();
        this.overdueDays = overdueDays;
        this.returned = false;
    }

    private static synchronized int nextItemNumber() {
        return ++itemCounter;
    }

    private static void validateOverdueDays(int overdueDays) {
        if (overdueDays < 0) {
            throw new InvalidOverdueDaysException("Overdue days cannot be negative: " + overdueDays);
        }
    }

    public abstract double getFinePerDay();

    public double calculateFine() {
        return overdueDays * getFinePerDay();
    }

    public void setOverdueDays(int overdueDays) {
        validateOverdueDays(overdueDays);
        this.overdueDays = overdueDays;
    }

    @Override
    public void markReturned() {
        returned = true;
    }

    public String getItemId() {
        return itemId;
    }

    public int getOverdueDays() {
        return overdueDays;
    }

    public boolean isReturned() {
        return returned;
    }

    @Override
    public final boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof LibraryItem that)) return false;
        return itemId.equals(that.itemId);
    }

    @Override
    public final int hashCode() {
        return itemId.hashCode();
    }
}
