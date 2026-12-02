package cloudstorage;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StorageService {
    private final Map<String, StorageItem> files = new HashMap<>();

    public void uploadFile(StorageItem item) {
        files.put(item.getFileId(), item);
    }

    public List<StorageItem> getActiveFiles() {
        return files.values().stream()
                .filter(StorageItem::isActive)
                .toList();
    }

    public double calculateTotalBill() {
        return files.values().stream()
                .filter(StorageItem::isActive)
                .mapToDouble(StorageItem::calculateStorageCost)
                .sum();
    }

    public StorageItem getMostExpensiveFile() {
        return files.values().stream()
                .filter(StorageItem::isActive)
                .max(Comparator.comparingDouble(StorageItem::calculateStorageCost))
                .orElseThrow(() -> new FileNotFoundInStorageException("No active files"));
    }

    public void archiveFile(String fileId) {
        StorageItem item = files.get(fileId);
        if (item == null) throw new FileNotFoundInStorageException("File not found: " + fileId);
        item.setActive(false);
    }

    public long countActiveFilesByType(Class<? extends StorageItem> type) {
        return files.values().stream()
                .filter(StorageItem::isActive)
                .filter(type::isInstance)
                .count();
    }

    // Generic: returns List<MediaFile> when called with MediaFile.class
    public <T extends StorageItem> List<T> getActiveFilesByType(Class<T> type) {
        return files.values().stream()
                .filter(StorageItem::isActive)
                .filter(type::isInstance)   // keep only that type
                .map(type::cast)            // safe cast
                .toList();
    }
}
