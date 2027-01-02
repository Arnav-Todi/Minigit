import java.io.IOException;
import java.util.Map;

class CommitCommand implements Command {
    private final Index index;
    private final CommitStore commits;
    private final BranchManager branches;

    CommitCommand(Index index, CommitStore commits, BranchManager branches) {
        this.index = index;
        this.commits = commits;
        this.branches = branches;
    }

    // args[0] is the message
    public void execute(String[] args) throws IOException {
        if (args.length != 1 || args[0].trim().isEmpty()) {
            System.out.println("Use: commit \"your message\"");
            return;
        }
        String parent = branches.headCommit();
        Map<String, String> files = index.entries();

        boolean nothingNew = parent == null
                ? files.isEmpty()
                : commits.load(parent).files.equals(files);
        if (nothingNew) {
            System.out.println("Nothing to commit.");
            return;
        }

        String message = args[0].replaceAll("[\\r\\n]+", " ").trim();
        String hash = commits.save(
                new Commit(message, parent, System.currentTimeMillis(), files));
        branches.updateHead(hash);
        System.out.println("Committed " + hash + ": " + message);
    }
}
