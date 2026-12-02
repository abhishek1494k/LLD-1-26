import java.util.Comparator;

/*
 * Comparator to sort Items by quantity (lowest first).
 * Use: Collections.sort(list, new ItemQuantityComparator());
 */
public class ItemQuantityComparator implements Comparator<Item> {
    @Override
    public int compare(Item o1, Item o2) {
        return Integer.compare(o1.getQuantity(), o2.getQuantity()); // quantity based on asc
    }
}
