import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

public class  Client {

    public static void main(String[] args) {
        Item i1 = new Item("1", "Bat", 10, 1000);
        Item i2 = new Item("2", "Bowl", 20, 200);
        Item i3 = new Item("3", "Shirt", 15, 800);
        Item i4 = new Item("4", "Ball", 50, 100);

        List<Item> items = new ArrayList<>();
        items.add(i1);
        items.add(i2);
        items.add(i3);

        // PriorityQueue: uses Item's compareTo (Comparable) -> smallest first
        PriorityQueue<Item> pq = new PriorityQueue<>();
        pq.add(i1);
        pq.add(i2);
        pq.add(i3);
        pq.add(i4);

        // println(pq) shows the internal heap order, NOT fully sorted;
        // only the head (first element) is guaranteed to be the smallest
        System.out.println(pq);

        // poll() removes the smallest each time -> prints in sorted order
        while (!pq.isEmpty()) {
            System.out.println(pq.poll());
        }

        // Comparator: sort by price instead of Item's natural order
        List<Item> items2 = new ArrayList<>();
        items2.add(i1);
        items2.add(i2);
        items2.add(i3);
        items2.add(i4);
        Collections.sort(items2, new ItemPriceComparator());
        System.out.println(items2);

        // Works only because Item implements Comparable<Item> (sorts by price)
        //        Collections.sort(items);
        //        for (Item item : items) {
        //            System.out.println(item);
        //        }

        // Subclasses: each IS-A Item, so they all fit in one List<Item>
        // and sort together using Item's compareTo (by price).
        List<Item> inventory = new ArrayList<>();
        inventory.add(new Electronics("4", "Laptop", 5, 50000, 24));
        inventory.add(new Clothing("5", "T-Shirt", 30, 500, "M"));
        inventory.add(new Book("6", "Clean Code", 12, 650, "Robert C. Martin"));

        Collections.sort(inventory);

        System.out.println();
        for (Item item : inventory) {
            System.out.println(item);   // calls each subclass's own toString()
        }

        // ===================== Milestone 2: generic inventory =====================
        System.out.println("\nInventory:");
        Inventory<Item> inv = new Inventory<>();
        inv.addItem(i1);
        inv.addItem(i2);
        System.out.println("getItem(\"1\") -> " + inv.getItem("1"));
        System.out.println("All items: " + inv.getAllItems().size());

        inv.addItem(new Item("1", "Bat v2", 5, 1200));              // duplicate id -> replaces old Bat
        System.out.println("After duplicate id: " + inv.getAllItems().size() + " items, getItem(\"1\") -> " + inv.getItem("1"));

        inv.removeItem("2");
        System.out.println("After removeItem(\"2\"): getItem(\"2\") -> " + inv.getItem("2"));

        Inventory<Electronics> gadgets = new Inventory<>();         // only Electronics allowed
        gadgets.addItem(new Electronics("8", "Phone", 3, 20000, 12));
        Electronics phone = gadgets.getItem("8");                   // no cast needed
        System.out.println("Gadget warranty: " + phone.getWarranty() + " months");

        // ===================== Milestone 3: recently viewed (LinkedList) =====================
        System.out.println("\nRecently viewed:");
        RecentlyViewedItems recent = new RecentlyViewedItems();
        for (int n = 1; n <= 12; n++) {                             // 12 views, limit is 10
            recent.addRecentlyViewedItem(new Item("R" + n, "Item" + n, 1, 100));
        }
        List<Item> viewed = recent.getRecentlyViewedItems();
        System.out.println("Size: " + viewed.size() + " (Item1, Item2 dropped)");
        System.out.println("Newest: " + viewed.get(0).getName() + ", oldest: " + viewed.get(viewed.size() - 1).getName());

        recent.addRecentlyViewedItem(new Item("R5", "Item5", 1, 100));  // viewed again -> moves to front
        viewed = recent.getRecentlyViewedItems();
        System.out.println("After viewing Item5 again: newest = " + viewed.get(0).getName() + ", size = " + viewed.size());

        // ===================== Milestone 4: order processing (PriorityQueue) =====================
        System.out.println("\nOrders:");
        OrderProcessor processor = new OrderProcessor();
        processor.addOrder(new Order("O3", false));
        processor.addOrder(new Order("O2", true));
        processor.addOrder(new Order("O1", false));
        processor.addOrder(new Order("O4", true));

        Order next;
        while ((next = processor.processOrder()) != null) {         // express first, then by id
            System.out.println("Processing " + next.getOrderId() + (next.isExpress() ? " (express)" : " (regular)"));
        }

        // ===================== Milestone 5: sorting + filtering =====================
        Inventory<Item> store = new Inventory<>();
        store.addItem(i1);                                          // Bat,   qty 10, price 1000
        store.addItem(i2);                                          // Bowl,  qty 20, price 200
        store.addItem(i3);                                          // Shirt, qty 15, price 800
        store.addItem(i4);                                          // Ball,  qty 50, price 100
        store.addItem(new Item("7", "Gloves", 0, 300));             // out of stock

        System.out.println("\nSorted by price:");
        printAll(store.getSortedItems(new ItemPriceComparator()));

        System.out.println("\nSorted by quantity:");
        printAll(store.getSortedItems(new ItemQuantityComparator()));

        System.out.println("\nPrice between 200 and 800:");
        printAll(store.filterByPriceRange(200, 800));

        System.out.println("\nAvailable (quantity > 0):");
        printAll(store.filterByAvailability());

        // ===================== Milestone 6: wishlist (Set) =====================
        System.out.println("\nWishlist:");
        Wishlist wishlist = new Wishlist();
        wishlist.addToWishlist(i1);
        wishlist.addToWishlist(i2);
        wishlist.addToWishlist(i1);                                   // same object again -> ignored
        wishlist.addToWishlist(new Item("2", "Bowl", 20, 200));       // new object, same id -> ignored
        System.out.println("Size: " + wishlist.getWishlist().size() + " -> " + wishlist.getWishlist());

        wishlist.removeFromWishlist(i1);
        wishlist.removeFromWishlist(i3);                              // never added
        System.out.println("Size: " + wishlist.getWishlist().size() + " -> " + wishlist.getWishlist());
    }

    private static void printAll(List<? extends Item> list) {
        for (Item item : list) {
            System.out.println("  " + item);
        }


    }
}
