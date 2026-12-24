import java.util.Map;

/** Owner: Soneesh. One snapshot in the history. */
public class Commit {
    public final String message;
    public final String parent; // null for the first commit
    public final long time;     // milliseconds
    public final Map<String, String> files; // file name -> hash

    public Commit(String message, String parent, long time, Map<String, String> files) {
        this.message = message;
        this.parent = parent;
        this.time = time;
        this.files = files;
    }
}
