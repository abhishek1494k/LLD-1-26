// Electronics IS-A Item, plus a warranty (in months)
public class Electronics extends Item {
    private int warranty;

    public Electronics(String id, String name, int quantity, int price, int warranty) {
        super(id, name, quantity, price);   // Item sets the common fields
        this.warranty = warranty;
    }

    public int getWarranty() {
        return warranty;
    }

    public void setWarranty(int warranty) {
        this.warranty = warranty;
    }

}
