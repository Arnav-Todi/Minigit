import java.io.IOException;

/** Owner: Soneesh. Turns commits into text and back, using ObjectStore. */
public class CommitStore {
    private final ObjectStore objects;

    public CommitStore(ObjectStore objects) {
        this.objects = objects;
    }

    /** Saves the commit and returns its hash. */
    public String save(Commit commit) throws IOException {
        throw new UnsupportedOperationException("TODO: Soneesh");
    }

    /** Loads the commit with this hash. */
    public Commit load(String hash) throws IOException {
        throw new UnsupportedOperationException("TODO: Soneesh");
    }
}
