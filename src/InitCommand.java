import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class InitCommand implements Command {
    public void execute(String[] args) throws IOException {
        Path repo = Paths.get(".minigit");

        if (Files.exists(repo)) {
            System.out.println("Repository already exists. Nothing changed.");
            return;
        }

        Files.createDirectories(Paths.get(".minigit", "objects"));
        Files.createDirectories(Paths.get(".minigit", "refs", "heads"));
        Files.createFile(Paths.get(".minigit", "index"));
        Files.write(Paths.get(".minigit", "HEAD"), "main".getBytes());
        Files.createFile(Paths.get(".minigit", "refs", "heads", "main"));

        System.out.println("Initialized empty Mini Git repository.");
    }
}