package library;

public class DvdItem extends LibraryItem {
    public DvdItem(int overdueDays) {
        super(overdueDays);
    }

    @Override
    public double getFinePerDay() {
        return 5.0;
    }
}
