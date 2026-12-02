import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;

public class Inventory<T extends Item> {
    HashMap<String, T> hash;


    public Inventory() {
        hash = new HashMap<>();
    }

    public Inventory(HashMap<String, T> items) {
        this.hash = items;
    }

    public void addItem(T item){
        hash.put(item.getId(), item);
    }

    public void removeItem(String id){
        hash.remove(id);
    }

    public T getItem(String id){
        return  hash.get(id);
    }

    public ArrayList<T> getAllItems(){
        return new ArrayList<>(hash.values());
    }

    // Returns all items sorted by the given Comparator (price, quantity, ...)
    public ArrayList<T> getSortedItems(Comparator<Item> comparator){
        ArrayList<T> list = getAllItems();
        list.sort(comparator);
        return list;
    }

    // Items with minPrice <= price <= maxPrice (both ends included)
    public ArrayList<T> filterByPriceRange(double minPrice, double maxPrice){
        ArrayList<T> result = new ArrayList<>();
        for (T item : hash.values()) {
            if (item.getPrice() >= minPrice && item.getPrice() <= maxPrice) {
                result.add(item);
            }
        }
        return result;
    }

    // Items that are in stock (quantity > 0)
    public ArrayList<T> filterByAvailability(){
        ArrayList<T> result = new ArrayList<>();
        for (T item : hash.values()) {
            if (item.getQuantity() > 0) {
                result.add(item);
            }
        }
        return result;
    }

}
