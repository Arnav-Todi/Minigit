import java.io.IOException;
import java.nio.file.Path;

/** Owner: Arnav. Reads and writes HEAD and refs/heads. */
public class BranchManager {
    private final Path repo; // the .minigit folder

    public BranchManager(Path repo) {
        this.repo = repo;
    }

    /** The name stored in HEAD, for example "main". */
    public String currentBranch() throws IOException {
        throw new UnsupportedOperationException("TODO: Arnav");
    }

    /** Latest commit hash on the current branch, or null if there is none. */
    public String headCommit() throws IOException {
        throw new UnsupportedOperationException("TODO: Arnav");
    }

    /** Points the current branch at this commit. */
    public void updateHead(String commitHash) throws IOException {
        throw new UnsupportedOperationException("TODO: Arnav");
    }
}
