package cloudstorage;

public class ArchiveFile extends StorageItem {
    public ArchiveFile(String name, double sizeInMb) { super(name, sizeInMb); }

    @Override
    public double getRatePerMb() { return 0.05; }
}
