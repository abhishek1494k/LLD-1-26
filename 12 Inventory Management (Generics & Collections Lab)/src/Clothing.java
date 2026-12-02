// Clothing IS-A Item, plus a size (S, M, L, ...)
public class Clothing extends Item {
    private String size;

    public Clothing(String id, String name, int quantity, int price, String size) {
        super(id, name, quantity, price);
        this.size = size;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

}
