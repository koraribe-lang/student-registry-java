import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class StudentRegistry {

    private final Map<String, String> students = new HashMap<>();

    public boolean add(String id, String name) {
        if (id == null || id.isBlank() ||
            name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                "ID and name are required");
        }
        return students.putIfAbsent(id, name) == null;
    }

    public Optional<String> find(String id) {
        return Optional.ofNullable(students.get(id));
    }

    public boolean remove(String id) {
        return students.remove(id) != null;
    }

    public int count() {
        return students.size();
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Test failed");
        }
    }

    public static void main(String[] args) {
        StudentRegistry r = new StudentRegistry();

        check(r.add("S1", "Sample Student"));
        check(!r.add("S1", "Duplicate"));
        check(r.find("S1").orElseThrow()
            .equals("Sample Student"));
        check(r.find("missing").isEmpty());

        try {
            r.add("", "Name");
            throw new AssertionError("Expected error");
        } catch (IllegalArgumentException expected) {
        }

        check(r.count() == 1);
        check(r.add("S2", "Second Student"));
        check(r.count() == 2);
        check(r.remove("S1"));
        check(r.find("S1").isEmpty());
        check(!r.remove("missing"));
        check(r.count() == 1);

        System.out.println("12 checks passed");
    }
}