import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class ObjectStore {
    private final Path objectsFolder;

    public ObjectStore(Path repo) {
        this.objectsFolder = repo.resolve("objects");
    }

    public String hash(byte[] data) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-1");
            byte[] result = digest.digest(data);

            String text = "";
            for (byte b : result) {
                text = text + String.format("%02x", b);
            }
            return text;
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-1 is not available");
        }
    }

    public String save(byte[] data) {
        String name = hash(data);
        Path file = objectsFolder.resolve(name);

        try {
            Files.createDirectories(objectsFolder);
            if (!Files.exists(file)) {
                Files.write(file, data);
            }
        } catch (IOException e) {
            throw new RuntimeException("Could not save object " + name);
        }
        return name;
    }

    public byte[] read(String hash) {
        try {
            return Files.readAllBytes(objectsFolder.resolve(hash));
        } catch (IOException e) {
            throw new RuntimeException("Could not read object " + hash);
        }
    }
}