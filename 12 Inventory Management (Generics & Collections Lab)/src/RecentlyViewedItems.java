import java.util.ArrayList;
import java.util.LinkedList;

public class RecentlyViewedItems {
    private LinkedList<Item> items;
    private Integer MAX_SIZE=10;

    public RecentlyViewedItems(){
        this.items = new LinkedList<>();
    }

    public void addRecentlyViewedItem(Item item){
        items.remove(item);

        items.addFirst(item);
        if(items.size() > MAX_SIZE){
            items.removeLast();
        }
    }

    public ArrayList<Item> getRecentlyViewedItems(){
        return new ArrayList<>(items);
    }
}
