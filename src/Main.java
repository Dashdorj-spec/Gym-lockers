import java.util.Scanner;

/** Reads commands, calls the classes and prints the results. */
public class Main {
    private static final String HELP = "Commands: put NAME SIZE, take NAME, where NAME, "
            + "status, report, day BARCODE, help, exit";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LockerRoom room = null;

        System.out.println("Enter the number of lockers, then their sizes on the next line:");
        while (room == null && scanner.hasNextLine()) {
            String countLine = scanner.nextLine();
            if (countLine.isBlank()) {
                continue;
            }
            String sizesLine = scanner.hasNextLine() ? scanner.nextLine() : "";
            try {
                room = createRoom(countLine, sizesLine);
                System.out.println(room.getStatus());
                System.out.println(HELP);
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
                System.out.println("Enter the number and the sizes again:");
            }
        }

        while (room != null && scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.equals("exit")) {
                break;
            }
            if (!line.isEmpty()) {
                System.out.println(execute(room, line));
            }
        }
    }

    /** Creates a locker room from two lines, for example "3" and "10 20 30". */
    public static LockerRoom createRoom(String countLine, String sizesLine) {
        int number = parseNumber(countLine.trim());
        LockerRoom room = new LockerRoom(number);
        String[] sizes = sizesLine.trim().split("\\s+");
        if (sizes.length != number) {
            throw new IllegalArgumentException("expected " + number + " locker sizes");
        }
        for (int i = 0; i < sizes.length; i++) {
            room.addLocker(parseNumber(sizes[i]));
        }
        return room;
    }

    /** Runs one command and returns its result, or a message with "Error:". */
    public static String execute(LockerRoom room, String line) {
        String[] words = line.trim().split("\\s+");
        try {
            switch (words[0]) {
                case "put":
                    checkLength(words, 3, "put NAME SIZE");
                    Locker given = room.put(new Student(words[1], parseNumber(words[2])));
                    return words[1] + " -> locker " + given.getNumber() + " (" + given.getSize() + " l)";
                case "take":
                    checkLength(words, 2, "take NAME");
                    return words[1] + " took the bag from locker " + room.take(words[1]).getNumber();
                case "where":
                    checkLength(words, 2, "where NAME");
                    return words[1] + ": locker " + room.where(words[1]).getNumber();
                case "status":
                    checkLength(words, 1, "status");
                    return room.getStatus();
                case "report":
                    checkLength(words, 1, "report");
                    return room.getReport();
                case "day":
                    checkLength(words, 2, "day BARCODE");
                    return runDay(words[1]);
                case "help":
                    return HELP;
                default:
                    return "Error: unknown command, type help";
            }
        } catch (IllegalArgumentException | IllegalStateException e) {
            return "Error: " + e.getMessage();
        }
    }

    /** Task 4: uses new empty lockers, so the current room is not changed. */
    public static String runDay(String barcode) {
        if (!barcode.matches("[0-9]{6}")) {
            throw new IllegalArgumentException("a barcode must have 6 digits");
        }
        LockerRoom room = createRoom("6", "10 20 20 30 50 80");
        String text = "";
        for (int i = 0; i < barcode.length(); i++) {
            int digit = barcode.charAt(i) - '0';
            text += runStep(room, "put S" + (i + 1) + " " + (digit + 1) * 5);
        }
        text += runStep(room, "take S2");
        text += runStep(room, "take S5");
        text += runStep(room, "put S7 40");
        text += runStep(room, "put S8 15");
        return text + execute(room, "report");
    }

    private static String runStep(LockerRoom room, String command) {
        return command + ": " + execute(room, command) + "\n";
    }

    private static int parseNumber(String word) {
        try {
            return Integer.parseInt(word);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("\"" + word + "\" is not a correct whole number");
        }
    }

    private static void checkLength(String[] words, int length, String format) {
        if (words.length != length) {
            throw new IllegalArgumentException("use the format: " + format);
        }
    }
}
