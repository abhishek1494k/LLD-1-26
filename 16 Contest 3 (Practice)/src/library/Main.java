package library;

// Contest 3 - Q1: Library items + FineService
public class Main {
    public static void main(String[] args) {
        FineService service = new FineService();
        BookItem book = new BookItem(3);         // 3 * 2.0 = 6.0
        MagazineItem mag = new MagazineItem(4);  // 4 * 1.0 = 4.0
        DvdItem dvd = new DvdItem(2);            // 2 * 5.0 = 10.0
        service.addItem(book);
        service.addItem(mag);
        service.addItem(dvd);

        System.out.println("Borrowed: " + service.getBorrowedItems().size());          // 3
        System.out.println("Total fine: " + service.getTotalOutstandingFine());        // 20.0
        System.out.println("DVDs borrowed: " + service.countBorrowedOfType(DvdItem.class)); // 1

        service.returnItem(dvd.getItemId());
        System.out.println("After returning DVD, fine: " + service.getTotalOutstandingFine()); // 10.0

        try { new BookItem(-1); }
        catch (InvalidOverdueDaysException e) { System.out.println("Caught: " + e.getMessage()); }
        try { service.returnItem("L-99"); }
        catch (ItemNotFoundException e) { System.out.println("Caught: " + e.getMessage()); }

        System.out.println("IDs: " + book.getItemId() + ", " + mag.getItemId() + ", " + dvd.getItemId());
    }
}
