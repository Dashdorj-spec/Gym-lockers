# Gym lockers (OOP, Assignment 1)

A console program that gives gym lockers to students.

## Run

    javac -encoding UTF-8 -d out src/*.java
    java -cp out Main
    java -cp out Tests

First enter the number of lockers and their sizes:

    6
    10 20 20 30 50 80

Then use the commands:

| Command | What it does |
|---|---|
| `put Aliya 15` | gives Aliya a locker for a 15-liter bag |
| `take Aliya` | Aliya takes the bag back |
| `where Aliya` | shows Aliya's locker |
| `status` | prints all lockers |
| `report` | prints all lockers, empty space and volumes |
| `day 230789` | runs Task 4 for a 6-digit barcode |
| `help`, `exit` | shows the commands, ends the program |

## Classes

- `Student` - a student with a bag
- `Locker` - one locker
- `LockerRoom` - all lockers and the rules
- `Main` - reads commands and prints results
- `Tests` - checks from Task 5
