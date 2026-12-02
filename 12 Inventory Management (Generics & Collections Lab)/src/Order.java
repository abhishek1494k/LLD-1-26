import java.util.PriorityQueue;

public class Order implements Comparable<Order> {
    String orderId;
    boolean isExpress;
    private PriorityQueue<Item> items;

    public Order(String orderId, boolean isExpress) {
        this.orderId = orderId;
        this.isExpress = isExpress;
    }

    public String getOrderId() {
        return orderId;
    }

    public boolean isExpress() {
        return isExpress;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setExpress(boolean express) {
        isExpress = express;
    }

    // Express orders come first; inside the same group, sort by orderId
    //   both express      -> compare orderId
    //   only this express -> this first  (-1)
    //   only other express-> other first (+1)
    //   neither express   -> compare orderId
    @Override
    public int compareTo(Order o) {
        if (this.isExpress && o.isExpress) {
            return this.orderId.compareTo(o.orderId);
        }
        if (this.isExpress) {
            return -1;
        }
        if (o.isExpress) {
            return +1;
        }
        return this.orderId.compareTo(o.orderId);
    }
}
