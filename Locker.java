public class Locker {
    private final int number;
    private final int size;
    private Student owner;

    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("a locker number must be positive");
        }
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("a locker size must be 1-100");
        }
        this.number = number;
        this.size = size;
    }

    public boolean isFree() {
        return owner == null;
    }

    public void put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("student cannot be null");
        }
        if (!isFree()) {
            throw new IllegalStateException("locker " + number + " is occupied");
        }
        if (student.getBagSize() > size) {
            throw new IllegalArgumentException("the bag does not fit locker " + number);
        }
        owner = student;
    }

    public Student take() {
        if (isFree()) {
            throw new IllegalStateException("locker " + number + " is free");
        }
        Student student = owner;
        owner = null;
        return student;
    }

    public int getEmptySpace() {
        return isFree() ? size : size - owner.getBagSize();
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

    public String describe() {
        if (isFree()) {
            return "Locker " + number + " (" + size + " l): free";
        }
        return "Locker " + number + " (" + size + " l): " + owner.getName()
                + ", bag " + owner.getBagSize() + " l";
    }

    public String describeWithEmptySpace() {
        if (isFree()) {
            return describe();
        }
        return describe() + ", empty " + getEmptySpace() + " l";
    }
}
