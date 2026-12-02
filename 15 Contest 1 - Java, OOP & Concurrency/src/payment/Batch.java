package payment;

import java.util.ArrayList;
import java.util.List;

// Generic container: works for Batch<Transaction>, Batch<String>, ...
public class Batch<T> {
    private final List<T> items;

    public Batch(List<T> items) { this.items = new ArrayList<>(items); }

    public int size() { return items.size(); }

    public List<T> getItems() { return List.copyOf(items); }

    // Splits into chunkCount roughly equal parts, e.g. 10 items / 3 chunks -> 4, 3, 3
    public List<List<T>> getChunks(int chunkCount) {
        if (chunkCount <= 0) throw new IllegalArgumentException("chunkCount must be > 0");
        List<List<T>> chunks = new ArrayList<>();
        int n = items.size();
        int base = n / chunkCount, extra = n % chunkCount, start = 0;
        for (int i = 0; i < chunkCount && start < n; i++) {
            int len = base + (i < extra ? 1 : 0);
            chunks.add(new ArrayList<>(items.subList(start, start + len)));
            start += len;
        }
        return chunks;
    }
}
