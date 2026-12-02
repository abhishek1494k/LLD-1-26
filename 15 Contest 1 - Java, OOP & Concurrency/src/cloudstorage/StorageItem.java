package cloudstorage;

import java.util.Objects;

// Parent class: common fields + cost formula. Subclasses only decide the rate.
public abstract class StorageItem {
    private static int counter = 0;          // shared by ALL files -> unique ids

    private final String fileId;
    private final String name;
    private double sizeInMb;
    private boolean active = true;

    protected StorageItem(String name, double sizeInMb) {
        validateSize(sizeInMb);              // check BEFORE using the id counter
        this.fileId = "F-" + (++counter);
        this.name = name;
        this.sizeInMb = sizeInMb;
    }

    private static void validateSize(double size) {
        if (size < 0) throw new InvalidFileSizeException("Size cannot be negative: " + size);
    }

    // Each subclass returns its own rate
    public abstract double getRatePerMb();

    // Polymorphism: getRatePerMb() calls the subclass version at runtime
    public double calculateStorageCost() {
        return sizeInMb * getRatePerMb();
    }

    public String getFileId() { return fileId; }
    public String getName() { return name; }
    public double getSizeInMb() { return sizeInMb; }
    public boolean isActive() { return active; }

    public void setSizeInMb(double sizeInMb) {
        validateSize(sizeInMb);
        this.sizeInMb = sizeInMb;
    }

    public void setActive(boolean active) { this.active = active; }

    // Equality only by fileId
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof StorageItem other)) return false;
        return fileId.equals(other.fileId);
    }

    @Override
    public int hashCode() { return Objects.hash(fileId); }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{" + fileId + ", " + name + ", " + sizeInMb + "MB, cost=" + calculateStorageCost() + "}";
    }
}
