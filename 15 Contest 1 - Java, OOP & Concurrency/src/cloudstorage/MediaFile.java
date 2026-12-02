package cloudstorage;

public class MediaFile extends StorageItem {
    public MediaFile(String name, double sizeInMb) { super(name, sizeInMb); }

    @Override
    public double getRatePerMb() { return 0.25; }
}
