import java.io.IOException;
import java.nio.file.Path;
import java.util.Map;

/** Owner: Pranay. The list of tracked files, kept in .minigit/index. */
public class Index {
    private final Path repo; // the .minigit folder

    public Index(Path repo) {
        this.repo = repo;
    }

    /** File name -> hash. */
    public Map<String, String> entries() throws IOException {
        throw new UnsupportedOperationException("TODO: Pranay");
    }

    /** Adds or updates a file, then writes the index to disk. */
    public void put(String file, String hash) throws IOException {
        throw new UnsupportedOperationException("TODO: Pranay");
    }

    /** Removes a file, then writes the index to disk. */
    public void remove(String file) throws IOException {
        throw new UnsupportedOperationException("TODO: Pranay");
    }

    /** Replaces the whole index (used by checkout). */
    public void replaceAll(Map<String, String> files) throws IOException {
        throw new UnsupportedOperationException("TODO: Pranay");
    }
}
