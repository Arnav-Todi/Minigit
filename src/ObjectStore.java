import java.io.IOException;
import java.nio.file.Path;

/** Owner: Pranay. Saves contents under .minigit/objects, named by SHA-1 hash. */
public class ObjectStore {
    private final Path repo; // the .minigit folder

    public ObjectStore(Path repo) {
        this.repo = repo;
    }

    /** Returns the SHA-1 hash of the data. Saves nothing. */
    public String hash(byte[] data) {
        throw new UnsupportedOperationException("TODO: Pranay");
    }

    /** Saves the data and returns its hash. */
    public String save(byte[] data) throws IOException {
        throw new UnsupportedOperationException("TODO: Pranay");
    }

    /** Returns the data saved under this hash. */
    public byte[] read(String hash) throws IOException {
        throw new UnsupportedOperationException("TODO: Pranay");
    }
}
