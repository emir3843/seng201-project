# University Course Registration System (SENG 201)

Java implementation of **Topic 1: University Course Registration System** using custom data structures built from scratch (no `java.util.LinkedList`, `Stack`, `Queue`, `ArrayList`, `Arrays.sort`, or `Collections.sort`).

All classes are in the `src` folder. `Main.java` runs the test scenarios of Task 1–4 one after another.

## Project Structure

```
src/
├── Student.java              Task 1 - student data
├── StudentList.java          Task 1 - singly linked list of students
├── RegistrationRequest.java  Task 2 - registration request data
├── RegistrationQueue.java    Task 2 - queue (FIFO) with linked list
├── DropRecord.java           Task 3 - course drop record data
├── DropStack.java            Task 3 - stack (LIFO) with linked list
├── UniversitySystem.java     Task 4 - integrates list, queue, stack + merge sort by GPA
└── Main.java                 runTask1() ... runTask4() test scenarios
```

## Tasks

- **Task 1 – Student List (Singly Linked List):** `addStudent`, `removeStudent`, `findStudent`, `printList`
- **Task 2 – Course Registration Queue (FIFO):** `enqueue`, `dequeue`, `size`, `printQueue`
- **Task 3 – Course Drop Stack (LIFO):** `push`, `pop`, `peek`, `printStack`
- **Task 4 – Integrated University System:** `addStudent`, `addRegistrationRequest`, `addDropRecord`, `processRegistrationRequest`, `printSystemState`, Merge Sort by GPA (descending). Extra feature: `undoLastDrop`

## Compile and Run

```bash
cd src
javac -encoding UTF-8 *.java
java Main
```
