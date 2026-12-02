import java.util.HashSet;
import java.util.Set;

/*
 * Customer's wishlist.
 * Set = no duplicates. Adding an item that is already there does nothing
 * (add() returns false). Duplicate check uses Item's equals()/hashCode() (by id).
 */
public class Wishlist {
    private Set<Item> wishlist = new HashSet<>();

    public void addToWishlist(Item item) {
        if (wishlist.add(item)) {
            System.out.println("Added to wishlist: " + item.getName());
        } else {
            System.out.println("Already in wishlist: " + item.getName());
        }
    }

    public void removeFromWishlist(Item item) {
        if (wishlist.remove(item)) {
            System.out.println("Removed from wishlist: " + item.getName());
        } else {
            System.out.println("Not in wishlist: " + item.getName());
        }
    }

    public Set<Item> getWishlist() {
        return wishlist;
    }
}
