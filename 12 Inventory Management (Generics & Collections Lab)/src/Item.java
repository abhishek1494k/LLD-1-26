/*
 * Collections.sort(list) needs to know HOW to compare two Items.
 * Without "implements Comparable<Item>" you get the error from the lecture:
 *   "no instance(s) of type variable(s) T exist so that Item conforms to Comparable<? super T>"
 * i.e. sort() only accepts lists whose elements are Comparable.
 *
 * Comparable = the object's NATURAL order, defined inside the class (here: by price).
 */
public class Item implements Comparable<Item> {
    private String id;
    private String name;
    private int quantity;
    private int price;

    public Item(String id, String name, int quantity, int price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getPrice() {
        return price;
    }

    // negative -> this comes first, 0 -> equal, positive -> other comes first
    // If u need 'this' to come first, return -ve value
    // If u need 'other' to come first, return +ve value
    @Override
    public int compareTo(Item other) {
      return this.name.compareTo(other.name);   // ascending by price
//        if(this.price < other.price) {
//            return -1;
//        }else if(this.price > other.price) {
//            return 1;
//        }
//        return 0;
    }

    @Override
    public String toString() {
        return name + " (id=" + id + ", qty=" + quantity + ", price=" + price + ")";
    }

    // Set (HashSet) uses hashCode() + equals() to decide "is this a duplicate?"
    // Without these, two Item objects with the same id are treated as DIFFERENT
    // (default compares memory address). Here: same id -> same item.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Item)) return false;
        Item other = (Item) o;
        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
