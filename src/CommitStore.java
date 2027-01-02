import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.TreeMap;

class CommitStore {
    private final ObjectStore objects;

    CommitStore(ObjectStore objects) {
        this.objects = objects;
    }

    // Turns a commit into text, saves it and returns its hash
    String save(Commit c) throws IOException {
        StringBuilder text = new StringBuilder();
        text.append("parent ").append(c.parent == null ? "none" : c.parent).append('\n');
        text.append("time ").append(c.time).append('\n');
        text.append("message ").append(c.message).append('\n');
        for (Map.Entry<String, String> f : c.files.entrySet()) {
            text.append("file ").append(f.getValue()).append(' ').append(f.getKey()).append('\n');
        }
        return objects.save(text.toString().getBytes(StandardCharsets.UTF_8));
    }

    // Reads the text back and rebuilds the commit
    Commit load(String hash) throws IOException {
        String text = new String(objects.read(hash), StandardCharsets.UTF_8);
        String parent = null;
        String message = "";
        long time = 0;
        Map<String, String> files = new TreeMap<>();

        for (String line : text.split("\n")) {
            if (line.startsWith("parent ")) {
                String value = line.substring(7);
                parent = value.equals("none") ? null : value;
            } else if (line.startsWith("time ")) {
                time = Long.parseLong(line.substring(5));
            } else if (line.startsWith("message ")) {
                message = line.substring(8);
            } else if (line.startsWith("file ")) {
                String[] parts = line.split(" ", 3); // file names may contain spaces
                files.put(parts[2], parts[1]);
            }
        }
        return new Commit(message, parent, time, files);
    }
}
