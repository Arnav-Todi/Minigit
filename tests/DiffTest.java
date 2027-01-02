import java.util.List;

public class DiffTest {
    public static void main(String[] args) {
        List<String> before = List.of("apple", "banana", "cherry");
        List<String> after = List.of("apple", "blueberry", "cherry", "date");
        new DiffEngine().diff(before, after).forEach(System.out::println);
    }
}