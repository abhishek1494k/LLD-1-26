package cloudstorage;

public class FileNotFoundInStorageException extends RuntimeException {
    public FileNotFoundInStorageException(String message) { super(message); }
}
