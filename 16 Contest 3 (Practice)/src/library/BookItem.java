package library;

public class BookItem extends LibraryItem {
    public BookItem(int overdueDays) {
        super(overdueDays);
    }

    @Override
    public double getFinePerDay() {
        return 2.0;
    }
}
