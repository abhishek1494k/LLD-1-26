package poll;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class BallotBox<T> {
    private final List<T> items;

    public BallotBox(List<T> items) {
        this.items = Objects.requireNonNull(items, "items");
    }

    public int size() {
        return items.size();
    }

    public List<T> getItems() {
        return items;
    }

    public List<List<T>> split(int parts) {
        if (parts <= 0) {
            throw new IllegalArgumentException("parts must be greater than zero");
        }
        List<List<T>> chunks = new ArrayList<>(parts);
        int baseSize = items.size() / parts;
        int remainder = items.size() % parts;
        int start = 0;
        for (int i = 0; i < parts; i++) {
            int chunkSize = baseSize + (i < remainder ? 1 : 0);
            int end = start + chunkSize;
            chunks.add(items.subList(start, end));
            start = end;
        }
        return chunks;
    }
}
