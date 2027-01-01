import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Owner: Arnav. Reads and writes HEAD and refs/heads. */
public class BranchManager {
    private final Path repo; // the .minigit folder

    public BranchManager(Path repo) {
        this.repo = repo;
    }

    /** The name stored in HEAD, for example "main". */
    public String currentBranch() throws IOException {
        return Files.readString(repo.resolve("HEAD")).trim();
    }

    /** Latest commit hash on the current branch, or null if there is none. */
    public String headCommit() throws IOException {
        String hash = Files.readString(branchFile()).trim();
        return hash.isEmpty() ? null : hash;
    }

    /** Points the current branch at this commit. */
    public void updateHead(String commitHash) throws IOException {
        Files.writeString(branchFile(), commitHash);
    }

    /** The file that stores the current branch's latest commit hash. */
    private Path branchFile() throws IOException {
        return repo.resolve("refs/heads/" + currentBranch());
    }
}