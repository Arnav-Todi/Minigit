import java.io.IOException;
import java.util.Date;

class LogCommand implements Command {
    private final CommitStore commits;
    private final BranchManager branches;

    LogCommand(CommitStore commits, BranchManager branches) {
        this.commits = commits;
        this.branches = branches;
    }

    public void execute(String[] args) throws IOException {
        String hash = branches.headCommit();
        if (hash == null) {
            System.out.println("No commits yet.");
            return;
        }
        while (hash != null) {
            Commit c = commits.load(hash);
            System.out.println("commit " + hash);
            System.out.println("Date:  " + new Date(c.time));
            System.out.println("       " + c.message);
            System.out.println();
            hash = c.parent;
        }
    }
}
