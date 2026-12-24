/** One locker. It is free when it has no owner. */
public class Locker {
    private static final int MIN_SIZE = 1;
    private static final int MAX_SIZE = 100;

    private int number;
    private int size;
    private Student owner; // null = the locker is free

    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("a locker number must be 1 or more");
        }
        if (size < MIN_SIZE || size > MAX_SIZE) {
            throw new IllegalArgumentException("a locker size must be " + MIN_SIZE + "-" + MAX_SIZE);
        }
        this.number = number;
        this.size = size;
    }

    public boolean isFree() {
        return owner == null;
    }

    /** True if the locker is free and the bag is not bigger than it. */
    public boolean canHold(Student student) {
        return isFree() && student.getBagSize() <= size;
    }

    public void put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("no student was given");
        }
        if (student.isBagInLocker()) {
            throw new IllegalStateException(student.getName() + " already has a locker");
        }
        if (!canHold(student)) {
            throw new IllegalStateException("locker " + number + " cannot hold this bag");
        }
        owner = student;
        owner.setBagInLocker(true);
    }

    /** Makes the locker free and returns the student who had it. */
    public Student take() {
        if (isFree()) {
            throw new IllegalStateException("locker " + number + " is already free");
        }
        Student student = owner;
        student.setBagInLocker(false);
        owner = null;
        return student;
    }

    /** Liters left in the locker; a free locker is completely empty. */
    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }

    @Override
    public String toString() {
        String text = "Locker " + number + " (" + size + " l): ";
        if (isFree()) {
            return text + "free";
        }
        return text + owner.getName() + ", bag " + owner.getBagSize() + " l";
    }
}
