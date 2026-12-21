// Abstract Base Class
abstract class CloudFile {
    protected String fileName;
    protected double sizeInMB;

    // Maximum permitted file size - cannot be altered by any file category
    static final double MAX_FILE_SIZE_MB = 5000.0;

    CloudFile(String fileName, double sizeInMB) {
        this.fileName = fileName;
        this.sizeInMB = sizeInMB;
    }

    // Common file validation procedure - final so subclasses cannot alter it
    public final boolean validateFile() {
        if (sizeInMB <= 0) {
            System.out.println("Validation Failed [" + fileName + "]: File size must be greater than 0 MB.");
            return false;
        }
        if (sizeInMB > MAX_FILE_SIZE_MB) {
            System.out.println("Validation Failed [" + fileName + "]: Exceeds maximum limit of " + MAX_FILE_SIZE_MB + " MB.");
            return false;
        }
        return true;
    }

    // Abstract method: Storage cost differs by file category
    public abstract double calculateStorageCost();

    // Common display helper
    public final void displayStorageDetails() {
        System.out.println("----------------------------------------");
        System.out.println("File Name : " + fileName);
        System.out.println("Category  : " + this.getClass().getSimpleName());
        System.out.println("Size      : " + sizeInMB + " MB");
        if (validateFile()) {
            System.out.println("Cost      : ₹" + calculateStorageCost());
        }
    }
}

// Subclass 1: Image File
class ImageFile extends CloudFile {
    private static final double RATE_PER_MB = 0.50;

    ImageFile(String fileName, double sizeInMB) {
        super(fileName, sizeInMB);
    }

    @Override
    public double calculateStorageCost() {
        return sizeInMB * RATE_PER_MB;
    }
}

// Subclass 2: Video File
class VideoFile extends CloudFile {
    private static final double RATE_PER_MB = 1.20;
    private static final double STREAMING_FEE = 10.0;

    VideoFile(String fileName, double sizeInMB) {
        super(fileName, sizeInMB);
    }

    @Override
    public double calculateStorageCost() {
        return (sizeInMB * RATE_PER_MB) + STREAMING_FEE;
    }
}

// Subclass 3: Document File
class DocumentFile extends CloudFile {
    private static final double RATE_PER_MB = 0.25;

    DocumentFile(String fileName, double sizeInMB) {
        super(fileName, sizeInMB);
    }

    @Override
    public double calculateStorageCost() {
        return sizeInMB * RATE_PER_MB;
    }
}

// Driver Class
public class CloudStorage {
    public static void main(String[] args) {
        CloudFile image = new ImageFile("vacation_photo.png", 20.0);
        CloudFile video = new VideoFile("tutorial.mp4", 500.0);
        CloudFile doc = new DocumentFile("resume.pdf", 4.0);
        CloudFile tooLarge = new VideoFile("raw_movie.mkv", 6000.0);

        CloudFile[] files = { image, video, doc, tooLarge };

        System.out.println("=== Cloud Storage Management ===");
        for (CloudFile file : files) {
            file.displayStorageDetails();
        }
    }
}