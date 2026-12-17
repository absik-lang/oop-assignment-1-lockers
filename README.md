# OOP Assignment 1: Classes and Objects

Java console solution for Tasks 1–5. The program uses fixed-size arrays and no external libraries.

## Run

Requires JDK 8 or newer. From the repository root:

    javac -d out *.java
    java -cp out Main

The default run prints the six lockers, then accepts `put <student> <liters>`, `take <student>`, `where <student>`, `status`, `report`, and `exit`. Bag and locker sizes are validated; `put` selects the smallest free locker that fits, breaking ties by locker number.

Run the personalized Task 4 scenario for barcode `261459` with `java -cp out Main --task4 261459`. Run the 10 Task 5 checks with `java -cp out Main --self-test`.

## Task 3 question

Yes. With lockers of 2 l and 3 l, if a 2 l bag arrives first, the smallest-fit rule puts it in the 2 l locker. A later 3 l bag is refused, even though both would fit if the first bag had been placed in the 3 l locker. The rule can be locally optimal while preventing a complete assignment.

## Task 4 result for barcode 261459

The six bags are 15, 35, 10, 25, 30, and 50 l. S6 is refused because the 50 l locker is assigned to S2 and the 80 l locker to S5. After S2 and S5 take their bags, S7 and S8 are assigned. Final result: 4 of 6 lockers occupied; 100 l free; 110 l occupied volume (90 l in bags, 20 l empty).

## UML

`Main` uses `LockerRoom`, which manages an array of `Locker` objects. Each `Locker` stores its size and current `Student`; each `Student` stores a name and bag size. `Tests` checks the operations and reports expected versus actual values.

```mermaid
classDiagram
    Main ..> LockerRoom : uses
    LockerRoom "1" --> "6" Locker : manages
    Locker "0..1" --> Student : stores
    Tests ..> LockerRoom : checks

    class Main {
        +main(args)
    }

    class LockerRoom {
        -lockers: Locker[]
    }

    class Locker {
        -size: int
        -student: Student
    }

    class Student {
        -name: String
        -bagSize: int
    }

    class Tests
```

