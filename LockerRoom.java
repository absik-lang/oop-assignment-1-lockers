public class LockerRoom {
    private final Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("locker room capacity must be positive");
        }
        lockers = new Locker[capacity];
    }

    public Locker addLocker(int size) {
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("a locker size must be 1-100");
        }
        if (count == lockers.length) {
            throw new IllegalStateException("locker room is full");
        }
        Locker locker = new Locker(count + 1, size);
        lockers[count++] = locker;
        return locker;
    }

    public Locker put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("student cannot be null");
        }
        if (findLocker(student.getName()) != null) {
            throw new IllegalStateException(student.getName() + " already has a locker");
        }
        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            if (locker.isFree() && locker.getSize() >= student.getBagSize()
                    && (best == null || locker.getSize() < best.getSize()
                    || (locker.getSize() == best.getSize()
                    && locker.getNumber() < best.getNumber()))) {
                best = locker;
            }
        }
        if (best == null) {
            throw new IllegalStateException("no free locker for " + student.getName());
        }
        best.put(student);
        return best;
    }

    public Locker take(String studentName) {
        Locker locker = findLocker(studentName);
        if (locker == null) {
            throw new IllegalStateException(studentName + " has no locker");
        }
        locker.take();
        return locker;
    }

    public Locker findLocker(String studentName) {
        if (studentName == null) {
            return null;
        }
        for (int i = 0; i < count; i++) {
            Student owner = lockers[i].getOwner();
            if (owner != null && owner.getName().equals(studentName)) {
                return lockers[i];
            }
        }
        return null;
    }

    public int getCount() {
        return count;
    }

    public Locker getLocker(int index) {
        if (index < 0 || index >= count) {
            throw new IndexOutOfBoundsException("locker index out of range");
        }
        return lockers[index];
    }

    public String printLockers() {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < count; i++) {
            if (i > 0) result.append(System.lineSeparator());
            result.append(lockers[i].describe());
        }
        return result.toString();
    }

    public String report() {
        StringBuilder result = new StringBuilder();
        int freeCount = 0;
        int occupiedCount = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagVolume = 0;
        int emptyVolume = 0;
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            if (i > 0) result.append(System.lineSeparator());
            result.append(locker.describeWithEmptySpace());
            if (locker.isFree()) {
                freeCount++;
                freeVolume += locker.getSize();
            } else {
                occupiedCount++;
                occupiedVolume += locker.getSize();
                bagVolume += locker.getOwner().getBagSize();
                emptyVolume += locker.getEmptySpace();
            }
        }
        result.append(System.lineSeparator()).append("Occupied lockers: ")
                .append(occupiedCount).append(" of ").append(count);
        result.append(System.lineSeparator()).append("Free volume: ")
                .append(freeVolume).append(" l");
        result.append(System.lineSeparator()).append("Occupied volume: ")
                .append(occupiedVolume).append(" l (bags ").append(bagVolume)
                .append(" l, empty ").append(emptyVolume).append(" l)");
        return result.toString();
    }
}
