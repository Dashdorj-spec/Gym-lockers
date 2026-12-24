/** A student with one bag. */
public class Student {
    private static final int MIN_BAG = 1;
    private static final int MAX_BAG = 100;

    private String name;
    private int bagSize;
    private boolean bagInLocker; // true while the bag is inside a locker

    public Student(String name, int bagSize) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("a student must have a name");
        }
        this.name = name;
        setBagSize(bagSize);
    }

    public void setBagSize(int size) {
        if (bagInLocker) {
            // otherwise the bag could become bigger than its locker
            throw new IllegalStateException(name + "'s bag is in a locker now");
        }
        if (size < MIN_BAG || size > MAX_BAG) {
            throw new IllegalArgumentException("a bag must have " + MIN_BAG + "-" + MAX_BAG + " l");
        }
        this.bagSize = size;
    }

    public void setBagInLocker(boolean bagInLocker) {
        this.bagInLocker = bagInLocker;
    }

    public String getName() {
        return name;
    }

    public int getBagSize() {
        return bagSize;
    }

    public boolean isBagInLocker() {
        return bagInLocker;
    }
}
