public class StudentRegistryTest {
    private static void check(boolean condition, String label) {
        if (!condition) {
            throw new AssertionError(label);
        }
    }

    private static void reject(StudentRegistry registry, String id, String name) {
        try {
            registry.add(id, name);
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("Accepted missing or blank student data");
    }

    public static void main(String[] args) {
        StudentRegistry registry = new StudentRegistry();
        check(registry.count() == 0, "New registry is empty");
        for (String invalid : new String[] {null, "", " ", "\t"}) {
            reject(registry, invalid, "Synthetic Student");
            reject(registry, "S1", invalid);
        }
        check(registry.count() == 0, "Invalid inputs leave registry empty");

        check(registry.add("Aa", "First Student"), "Add first ID");
        check(registry.add("BB", "Second Student"), "Distinct colliding ID");
        check(!registry.add(new String("Aa"), "Duplicate"), "Equal ID is a duplicate");
        check(registry.find("Aa").orElseThrow().equals("First Student"), "Original preserved");
        check(registry.find("BB").orElseThrow().equals("Second Student"), "Collision preserved");
        check(registry.remove("Aa"), "Remove existing ID");
        check(registry.add("Aa", "New Student"), "Re-register removed ID");
        check(registry.count() == 2, "Final count");
        check(registry.find(null).isEmpty(), "Null search");
        check(!registry.remove(null), "Null removal");

        System.out.println("20 additional checks passed");
    }
}
