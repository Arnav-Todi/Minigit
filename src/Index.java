import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Index {
    private final Path indexFile;
    private Map<String, String> files = new HashMap<>();

    public Index(Path repo) {
        this.indexFile = repo.resolve("index");
        load();
    }

    public Map<String, String> entries() {
        return new HashMap<>(files);
    }

    public void put(String file, String hash) {
        files.put(file, hash);
        save();
    }

    public void remove(String file) {
        files.remove(file);
        save();
    }

    public void replaceAll(Map<String, String> files) {
        this.files = new HashMap<>(files);
        save();
    }

    private void load() {
        if (!Files.exists(indexFile)) {
            return;
        }
        try {
            for (String line : Files.readAllLines(indexFile)) {
                int space = line.indexOf(' ');
                if (space == -1) {
                    continue;
                }
                String hash = line.substring(0, space);
                String file = line.substring(space + 1);
                files.put(file, hash);
            }
        } catch (IOException e) {
            throw new RuntimeException("Could not read the index");
        }
    }

    private void save() {
        List<String> lines = new ArrayList<>();
        for (String file : files.keySet()) {
            lines.add(files.get(file) + " " + file);
        }
        try {
            Files.createDirectories(indexFile.getParent());
            Files.write(indexFile, lines);
        } catch (IOException e) {
            throw new RuntimeException("Could not save the index");
        }
    }
}