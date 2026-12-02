import java.util.Comparator;

/*
 * Comparator = an EXTRA sort order, written OUTSIDE the Item class.
 *   Comparable (in Item)  -> one natural order (here: by name)
 *   Comparator (this)     -> any other order you want (here: by price)
 *
 * Use: Collections.sort(list, new ItemPriceComparator());
 */
public class ItemPriceComparator implements Comparator<Item> {
    @Override
    public int compare(Item o1, Item o2) {
        // price is int, so Integer.compare (lecture used Double.compare, also works)
        return Integer.compare(o1.getPrice(), o2.getPrice()); // price based on asc
    }
}
