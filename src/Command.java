import java.io.IOException;

/** Every command (init, add, commit ...) implements this. */
public interface Command {
    void execute(String[] args) throws IOException;
}
