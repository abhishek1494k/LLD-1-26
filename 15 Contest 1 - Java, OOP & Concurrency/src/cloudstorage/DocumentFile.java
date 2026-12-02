package cloudstorage;

public class DocumentFile extends StorageItem {
    public DocumentFile(String name, double sizeInMb) { super(name, sizeInMb); }

    @Override
    public double getRatePerMb() { return 0.10; }
}
