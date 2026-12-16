# OOP Assignment 1: Classes and Objects

Java console solution for Tasks 1-5. The program uses fixed-size arrays; it does not use collections or external libraries.


## Run

Requires a JDK (Java 8 or newer). From this directory:

```text
javac -d out src\*.java
java -cp out Main
```

The default run creates and prints the six Task 1 lockers, then accepts one command per line:

```text
put Aliya 15
take Aliya
where Aliya
status
report
exit
```

Invalid commands and values print an `Error:` message and the program continues. Bag sizes and locker sizes must be 1-100 liters. `put` selects the smallest free locker that fits; ties go to the lower locker number.

Run the Task 4 day for the barcode used in this solution (`261459`):

```text
java -cp out Main --task4 261459
```

Use `java -cp out Main --self-test` to run the 10 checks for Task 5. It prints the expected and actual value for each check and a pass/fail result.

## Task 3 question

Yes, the rule can refuse a student even when a different assignment would fit everyone. Take two lockers of 2 l and 3 l. If the first student has a 2 l bag, the smallest-fit rule puts it in the 2 l locker. A later student with a 3 l bag is then refused. If the first bag had instead gone into the 3 l locker, both students could be accommodated. The rule is locally optimal but does not reserve larger lockers for students who arrive later.

## Task 4 result for barcode 261459

The barcode digits produce bags of 15, 35, 10, 25, 30 and 50 l. The 50 l bag for S6 is refused because the 50 l locker is already assigned to S2 and the 80 l locker is assigned to S5. After S2 and S5 take their bags, S7 and S8 are assigned as directed.

```text
S1 -> locker 2 (20 l)
S2 -> locker 5 (50 l)
S3 -> locker 1 (10 l)
S4 -> locker 4 (30 l)
S5 -> locker 6 (80 l)
Error: no free locker for S6
S7 -> locker 5 (50 l)
S8 -> locker 2 (20 l)
Locker 1 (10 l): S3, bag 10 l, empty 0 l
Locker 2 (20 l): S8, bag 15 l, empty 5 l
Locker 3 (20 l): free
Locker 4 (30 l): S4, bag 25 l, empty 5 l
Locker 5 (50 l): S7, bag 40 l, empty 10 l
Locker 6 (80 l): free
Occupied lockers: 4 of 6
Free volume: 100 l
Occupied volume: 110 l (bags 90 l, empty 20 l)
```

## UML

```mermaid
classDiagram
    class Student {
      -String name
      -int bagSize
      +Student(String, int)
      +getName() String
      +getBagSize() int
      +setBagSize(int) void
    }
    class Locker {
      -int number
      -int size
      -Student owner
      +Locker(int, int)
      +isFree() boolean
      +put(Student) void
      +take() Student
      +getEmptySpace() int
      +getNumber() int
      +getSize() int
      +getOwner() Student
      +describe() String
      +describeWithEmptySpace() String
    }
    class LockerRoom {
      -Locker[] lockers
      -int count
      +LockerRoom(int)
      +addLocker(int) Locker
      +put(Student) Locker
      +take(String) Locker
      +findLocker(String) Locker
      +getCount() int
      +getLocker(int) Locker
      +printLockers() String
      +report() String
    }
    class Main {
      -int[] STANDARD_SIZES
      +main(String[]) void
    }
    LockerRoom "1" o-- "0..*" Locker : contains
    Locker "0..1" --> "1" Student : owner
    Main ..> LockerRoom : creates and calls
```

## AI use

ChatGPT was used to draft and review the Java implementation, explain the greedy-allocation counterexample, and prepare the Task 4 run for barcode 261459. Review the code and be ready to explain it during the defense.
