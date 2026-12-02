package cloudstorage;

public class Main {
    public static void main(String[] args) {
        StorageService service = new StorageService();
        DocumentFile doc = new DocumentFile("resume.pdf", 100);   // 100 * 0.10 = 10
        MediaFile video = new MediaFile("trip.mp4", 200);         // 200 * 0.25 = 50
        ArchiveFile zip = new ArchiveFile("backup.zip", 400);     // 400 * 0.05 = 20
        service.uploadFile(doc);
        service.uploadFile(video);
        service.uploadFile(zip);

        System.out.println("Active: " + service.getActiveFiles().size());
        System.out.println("Total bill: " + service.calculateTotalBill());          // 80.0
        System.out.println("Most expensive: " + service.getMostExpensiveFile());    // video
        System.out.println("Media count: " + service.countActiveFilesByType(MediaFile.class));
        System.out.println("Docs: " + service.getActiveFilesByType(DocumentFile.class));

        service.archiveFile(video.getFileId());
        System.out.println("After archiving video, bill: " + service.calculateTotalBill()); // 30.0

        try { new MediaFile("bad.mp4", -5); }
        catch (InvalidFileSizeException e) { System.out.println("Caught: " + e.getMessage()); }

        try { service.archiveFile("F-99"); }
        catch (FileNotFoundInStorageException e) { System.out.println("Caught: " + e.getMessage()); }

        System.out.println("doc equals itself by id: " + doc.equals(doc) + ", doc equals zip: " + doc.equals(zip));
    }
}
