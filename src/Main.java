import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {
        CommandParser parser = new CommandParser();
        Path repo = Path.of(".minigit");
        parser.register("branch", new BranchCommand(repo, new BranchManager(repo)));
        parser.register("init", new InitCommand());
        parser.register("add", new AddCommand());
        Index index = new Index(repo);
        CommitStore commits = new CommitStore(new ObjectStore(repo));
        BranchManager branches = new BranchManager(repo);
        parser.register("commit", new CommitCommand(index, commits, branches));
        parser.register("log", new LogCommand(commits, branches));
        if (args.length > 0 && !args[0].equals("init") && !Files.isDirectory(repo)) {
            System.out.println("Not a minigit repository. Run init first.");
            return;
        }
        parser.run(args);
    }
}
