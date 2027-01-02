import java.util.Map;
import java.util.TreeMap;

class Commit {
    String message, parent;   // parent is null for the first commit
    long time;
    Map<String, String> files; // file name -> hash

    Commit(String message, String parent, long time, Map<String, String> files) {
        this.message = message;
        this.parent = parent;
        this.time = time;
        this.files = new TreeMap<>(files); // own copy, in a fixed order
    }
}
