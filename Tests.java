public class Tests {
    private static int passed;
    private static int failed;

    public static void run() {
        passed = 0;
        failed = 0;
        check("put bag 15", "locker 2 (20 l)", () -> {
            LockerRoom r = room();
            return location(r.put(new Student("Aliya", 15)));
        });
        check("equal-size tie", "locker 2 (20 l)", () -> {
            LockerRoom r = room();
            r.put(new Student("A", 1));
            return location(r.put(new Student("B", 20)));
        });
        check("exact fit 10 l", "locker 1 (10 l)", () -> {
            LockerRoom r = room();
            return location(r.put(new Student("A", 10)));
        });
        check("take releases locker", "locker 2 (20 l)", () -> {
            LockerRoom r = room();
            r.put(new Student("A", 15));
            r.take("A");
            return location(r.put(new Student("B", 20)));
        });
        check("bag too large", "Error: no free locker for A", () -> {
            LockerRoom r = new LockerRoom(1);
            r.addLocker(10);
            try { r.put(new Student("A", 11)); }
            catch (IllegalStateException e) { return "Error: " + e.getMessage(); }
            return "unexpected success";
        });
        check("reject bag size 0", "Error: a bag must have 1-100 l", () -> {
            try { new Student("A", 0); }
            catch (IllegalArgumentException e) { return "Error: " + e.getMessage(); }
            return "unexpected success";
        });
        check("reject locker size 101", "Error: a locker size must be 1-100", () -> {
            try { new Locker(1, 101); }
            catch (IllegalArgumentException e) { return "Error: " + e.getMessage(); }
            return "unexpected success";
        });
        check("duplicate student", "Error: A already has a locker", () -> {
            LockerRoom r = room();
            r.put(new Student("A", 5));
            try { r.put(new Student("A", 5)); }
            catch (IllegalStateException e) { return "Error: " + e.getMessage(); }
            return "unexpected success";
        });
        check("take unknown student", "Error: Bob has no locker", () -> {
            try { room().take("Bob"); }
            catch (IllegalStateException e) { return "Error: " + e.getMessage(); }
            return "unexpected success";
        });
        check("non-numeric bag size", "Error: bag size must be an integer", () -> {
            try { Main.parseIntegerForTest("abc"); }
            catch (IllegalArgumentException e) { return "Error: " + e.getMessage(); }
            return "unexpected success";
        });
        System.out.println("Tests: " + passed + " passed, " + failed + " failed");
    }

    private static LockerRoom room() {
        LockerRoom r = new LockerRoom(3);
        r.addLocker(10);
        r.addLocker(20);
        r.addLocker(20);
        return r;
    }

    private static String location(Locker locker) {
        return "locker " + locker.getNumber() + " (" + locker.getSize() + " l)";
    }

    private static void check(String label, String expected, Check check) {
        String actual;
        try { actual = check.run(); }
        catch (RuntimeException e) { actual = "unexpected exception: " + e.getMessage(); }
        boolean ok = expected.equals(actual);
        if (ok) passed++; else failed++;
        System.out.println(label + " | expected: " + expected + " | actual: " + actual
                + " | " + (ok ? "PASS" : "FAIL"));
    }

    private interface Check { String run(); }
}
