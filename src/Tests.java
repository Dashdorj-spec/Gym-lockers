/** Task 5: runs the program on known data and compares the results. */
public class Tests {
    private static int number = 0;
    private static int passed = 0;

    public static void main(String[] args) {
        System.out.println("--- Normal cases ---");
        check("", "put Aliya 15", "Aliya -> locker 2 (20 l)");
        check("put Aliya 15", "put Erlan 18", "Erlan -> locker 3 (20 l)");
        check("put Aliya 15", "take Aliya", "Aliya took the bag from locker 2");
        check("put Dias 25", "where Dias", "Dias: locker 4");
        check("put Aliya 15; take Aliya", "put Dana 20", "Dana -> locker 2 (20 l)");

        System.out.println("--- Edge cases ---");
        check("", "put Aliya 20", "Aliya -> locker 2 (20 l)");
        check("", "put Aliya 21", "Aliya -> locker 4 (30 l)");
        check("", "put Aliya 1", "Aliya -> locker 1 (10 l)");
        check("", "put Aliya 80", "Aliya -> locker 6 (80 l)");
        check("", "put Aliya 81", "Error: no free locker for Aliya");
        check("", "put Aliya 100", "Error: no free locker for Aliya");
        check("put A 1; put B 1; put C 1; put D 1; put E 1; put F 1", "put G 1",
                "Error: no free locker for G");

        System.out.println("--- Wrong input ---");
        check("", "put Erlan 0", "Error: a bag must have 1-100 l");
        check("", "put Erlan 101", "Error: a bag must have 1-100 l");
        check("", "put Erlan -5", "Error: a bag must have 1-100 l");
        check("", "put Erlan abc", "Error: \"abc\" is not a correct whole number");
        check("", "put Erlan", "Error: use the format: put NAME SIZE");
        check("put Aliya 15", "put Aliya 5", "Error: Aliya already has a locker");
        check("", "take Bob", "Error: Bob has no locker");
        check("put Aliya 15; take Aliya", "take Aliya", "Error: Aliya has no locker");
        check("", "hello", "Error: unknown command, type help");
        checkLockers("3", "10 0 30", "Error: a locker size must be 1-100");
        checkLockers("3", "10 101 30", "Error: a locker size must be 1-100");

        System.out.println("Passed: " + passed + " of " + number);
    }

    /** Every test starts with the empty lockers from Task 1. */
    private static void check(String before, String command, String expected) {
        LockerRoom room = Main.createRoom("6", "10 20 20 30 50 80");
        String input = command;
        if (!before.isEmpty()) {
            String[] commands = before.split("; ");
            for (int i = 0; i < commands.length; i++) {
                Main.execute(room, commands[i]);
            }
            input = before + "; " + command;
        }
        print(input, expected, Main.execute(room, command));
    }

    private static void checkLockers(String countLine, String sizesLine, String expected) {
        String actual;
        try {
            actual = Main.createRoom(countLine, sizesLine).getStatus();
        } catch (IllegalArgumentException | IllegalStateException e) {
            actual = "Error: " + e.getMessage();
        }
        print("lockers " + countLine + ": " + sizesLine, expected, actual);
    }

    private static void print(String input, String expected, String actual) {
        number++;
        String result = "FAIL";
        if (expected.equals(actual)) {
            result = "PASS";
            passed++;
        }
        System.out.println(number + " | " + input + " | " + expected + " | " + actual + " | " + result);
    }
}
