import java.io.IOException;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {
        CommandParser parser = new CommandParser();
        Path repo = Path.of(".minigit");
        parser.register("branch", new BranchCommand(repo, new BranchManager(repo)));
        parser.register("init", new InitCommand());
        parser.register("add", new AddCommand());
        parser.run(args);
    }
}
