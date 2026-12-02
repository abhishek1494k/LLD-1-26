package library;

public class MagazineItem extends LibraryItem {
    public MagazineItem(int overdueDays) {
        super(overdueDays);
    }

    @Override
    public double getFinePerDay() {
        return 1.0;
    }
}
