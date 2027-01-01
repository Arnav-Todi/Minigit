import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

/** "branch" lists branches; "branch name" creates one. */
public class BranchCommand implements Command {
    private final Path heads;
    private final BranchManager branches;

    public BranchCommand(Path repo, BranchManager branches) {
        this.heads = repo.resolve("refs/heads");
        this.branches = branches;
    }

    @Override
    public void execute(String[] args) throws IOException {
        if (!Files.isDirectory(heads)) {
            System.out.println("Not a minigit repository. Run init first.");
        } else if (args.length == 0) {
            list();
        } else {
            create(args[0]);
        }
    }

    private void list() throws IOException {
        String current = branches.currentBranch();
        try (Stream<Path> files = Files.list(heads)) {
            files.map(file -> file.getFileName().toString())
                 .sorted()
                 .forEach(name -> System.out.println((name.equals(current) ? "* " : "  ") + name));
        }
    }

    private void create(String name) throws IOException {
        String head = branches.headCommit();
        if (!name.matches("[A-Za-z0-9_-]+")) {
            System.out.println("Use only letters, numbers, - and _ in branch names.");
        } else if (head == null) {
            System.out.println("Commit something before creating a branch.");
        } else if (Files.exists(heads.resolve(name))) {
            System.out.println("That branch already exists.");
        } else {
            Files.writeString(heads.resolve(name), head);
            System.out.println("Created branch " + name);
        }
    }
}