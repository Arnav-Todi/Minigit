import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/** Maps a word such as "add" to the Command that handles it. */
public class CommandParser {
    private final Map<String, Command> commands = new LinkedHashMap<>();

    public void register(String name, Command command) {
        commands.put(name, command);
    }

    public void run(String[] args) throws IOException {
        if (args.length == 0 || !commands.containsKey(args[0])) {
            System.out.println("Valid commands: " + commands.keySet());
            return;
        }
        // pass on only what comes after the command name
        String[] rest = Arrays.copyOfRange(args, 1, args.length);
        commands.get(args[0]).execute(rest);
    }
}
