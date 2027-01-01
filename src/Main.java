import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        CommandParser parser = new CommandParser();
        // commands get registered here, for example:
        // parser.register("branch", new BranchCommand());
        parser.run(args);
    }
}
