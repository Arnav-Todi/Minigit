import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class AddCommand implements Command {
    public void execute(String[] args) throws IOException {
        if (!Files.exists(Paths.get(".minigit"))) {
            System.out.println("Error: no repository here. Run init first.");
            return;
        }
        if (args.length == 0) {
            System.out.println("Error: please give a file name.");
            return;
        }

        ObjectStore store = new ObjectStore(Paths.get(".minigit"));
        Index index = new Index(Paths.get(".minigit"));

        for (String name : args) {
            Path path = Paths.get(name).normalize();
            String file = path.toString();

            if (path.getParent() != null || Files.isDirectory(path)) {
                System.out.println("Error: only files in this folder can be added: " + name);
            } else if (Files.exists(path)) {
                // use the name exactly as it is spelled on disk
                file = path.toRealPath().getFileName().toString();
                Blob blob = new Blob(Files.readAllBytes(path));
                String hash = store.save(blob.getData());
                index.put(file, hash);
                System.out.println("Added: " + file);
            } else if (index.entries().containsKey(file)) {
                index.remove(file);
                System.out.println("Removed deleted file: " + file);
            } else {
                System.out.println("Error: file not found: " + file);
            }
        }
    }
}