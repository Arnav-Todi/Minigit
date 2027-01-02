import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class HistoryTest {
    public static void main(String[] args) throws IOException {
        // a throwaway repository, so no real files are touched
        Path repo = Files.createTempDirectory("minigit-test");
        Files.createDirectories(repo.resolve("refs/heads"));
        Files.writeString(repo.resolve("HEAD"), "main");
        Files.createFile(repo.resolve("refs/heads/main"));

        ObjectStore objects = new ObjectStore(repo);
        Index index = new Index(repo);
        BranchManager branches = new BranchManager(repo);
        CommitStore commits = new CommitStore(objects);
        Command commit = new CommitCommand(index, commits, branches);
        Command log = new LogCommand(commits, branches);

        log.execute(new String[0]);                  // No commits yet.
        commit.execute(new String[]{"empty"});       // Nothing to commit.

        String[] messages = {"first", "second", "third"};
        for (int i = 0; i < messages.length; i++) {
            index.put("my notes.txt", objects.save(("version " + i).getBytes()));
            commit.execute(new String[]{messages[i]});
        }
        commit.execute(new String[]{"again"});       // Nothing to commit.
        log.execute(new String[0]);                  // third, second, first

        Commit latest = commits.load(branches.headCommit());
        System.out.println("File name kept: " + latest.files.containsKey("my notes.txt"));
    }
}
