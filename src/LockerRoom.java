    /** All lockers of the gym. The rules for giving out lockers are here. */
public class LockerRoom {
    private static final int MAX_CAPACITY = 1000;

    private Locker[] lockers;
    private int count; // how many lockers are really added

    public LockerRoom(int capacity) {
        if (capacity < 1 || capacity > MAX_CAPACITY) {
            throw new IllegalArgumentException("the number of lockers must be 1-" + MAX_CAPACITY);
        }
        lockers = new Locker[capacity];
        count = 0;
    }

    public void addLocker(int size) {
        if (count == lockers.length) {
            throw new IllegalStateException("there is no place for one more locker");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    /** Puts the bag into the best locker and returns this locker. */
    public Locker put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("no student was given");
        }
        // Rule 3: only one locker at a time
        if (findByName(student.getName()) != null) {
            throw new IllegalStateException(student.getName() + " already has a locker");
        }
        Locker best = findBestLocker(student);
        if (best == null) {
            throw new IllegalStateException("no free locker for " + student.getName());
        }
        best.put(student);
        return best;
    }

    /** Frees the student's locker and returns it. */
    public Locker take(String name) {
        Locker locker = where(name);
        locker.take();
        return locker;
    }

    /** Returns the student's locker, or an error if there is none. */
    public Locker where(String name) {
        Locker locker = findByName(name);
        if (locker == null) {
            throw new IllegalStateException(name + " has no locker");
        }
        return locker;
    }

    public String getStatus() {
        String text = "";
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                text += "\n";
            }
            text += lockers[i];
        }
        return text;
    }

    public String getReport() {
        String text = "";
        int occupied = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int emptyVolume = 0;
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            text += locker;
            if (locker.isFree()) {
                freeVolume += locker.getSize();
            } else {
                text += ", empty " + locker.getEmptySpace() + " l";
                occupied++;
                occupiedVolume += locker.getSize();
                emptyVolume += locker.getEmptySpace();
            }
            text += "\n";
        }
        int bagVolume = occupiedVolume - emptyVolume;
        text += "Occupied lockers: " + occupied + " of " + count + "\n";
        text += "Free volume: " + freeVolume + " l\n";
        text += "Occupied volume: " + occupiedVolume + " l (bags " + bagVolume
                + " l, empty " + emptyVolume + " l)";
        return text;
    }

    public int getCount() {
        return count;
    }

    /**
     * Rule 2: the smallest free locker that fits. The sign is "<", not "<=",
     * so with equal sizes the locker with the smaller number stays the best.
     */
    private Locker findBestLocker(Student student) {
        Locker best = null;
        for (int i = 0; i < count; i++) {
            if (lockers[i].canHold(student)
                    && (best == null || lockers[i].getSize() < best.getSize())) {
                best = lockers[i];
            }
        }
        return best;
    }

    private Locker findByName(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }
}
