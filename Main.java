import java.util.Scanner;

public class Main {
    private static final int[] STANDARD_SIZES = {10, 20, 20, 30, 50, 80};

    public static void main(String[] args) {
        try {
            if (args.length > 0 && "--self-test".equals(args[0])) {
                Tests.run();
                return;
            }
            if (args.length > 0 && "--task4".equals(args[0])) {
                String barcode = args.length > 1 ? args[1] : "261459";
                runPersonalDay(barcode);
                return;
            }
            LockerRoom room = standardRoom();
            System.out.println(room.printLockers());
            System.out.println("Commands: put <name> <bag-liters>, take <name>, where <name>, status, report, exit");
            runCommands(room, new Scanner(System.in));
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static LockerRoom standardRoom() {
        LockerRoom room = new LockerRoom(STANDARD_SIZES.length);
        for (int size : STANDARD_SIZES) room.addLocker(size);
        return room;
    }

    private static void runCommands(LockerRoom room, Scanner scanner) {
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) continue;
            String[] words = line.split("\\s+");
            try {
                if ("exit".equals(words[0])) return;
                if ("put".equals(words[0])) {
                    if (words.length != 3) throw new IllegalArgumentException("use: put <name> <bag-liters>");
                    int size = parseInteger(words[2]);
                    Locker locker = room.put(new Student(words[1], size));
                    System.out.println(words[1] + " -> locker " + locker.getNumber()
                            + " (" + locker.getSize() + " l)");
                } else if ("take".equals(words[0])) {
                    if (words.length != 2) throw new IllegalArgumentException("use: take <name>");
                    Locker locker = room.take(words[1]);
                    System.out.println(words[1] + " took the bag from locker " + locker.getNumber());
                } else if ("where".equals(words[0])) {
                    if (words.length != 2) throw new IllegalArgumentException("use: where <name>");
                    Locker locker = room.findLocker(words[1]);
                    if (locker == null) throw new IllegalStateException(words[1] + " has no locker");
                    System.out.println(words[1] + ": locker " + locker.getNumber());
                } else if ("status".equals(words[0])) {
                    System.out.println(room.printLockers());
                } else if ("report".equals(words[0])) {
                    System.out.println(room.report());
                } else {
                    throw new IllegalArgumentException("unknown command: " + words[0]);
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static int parseInteger(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("bag size must be an integer");
        }
    }

    static int parseIntegerForTest(String text) {
        return parseInteger(text);
    }

    private static void runPersonalDay(String barcode) {
        if (barcode == null || !barcode.matches("\\d{6}")) {
            throw new IllegalArgumentException("barcode must contain exactly 6 digits");
        }
        LockerRoom room = standardRoom();
        for (int i = 0; i < barcode.length(); i++) {
            int bagSize = (Character.digit(barcode.charAt(i), 10) + 1) * 5;
            putForDay(room, "S" + (i + 1), bagSize);
        }
        room.take("S2");
        room.take("S5");
        putForDay(room, "S7", 40);
        putForDay(room, "S8", 15);
        System.out.println(room.report());
    }

    private static void putForDay(LockerRoom room, String name, int bagSize) {
        try {
            Locker locker = room.put(new Student(name, bagSize));
            System.out.println(name + " -> locker " + locker.getNumber()
                    + " (" + locker.getSize() + " l)");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
