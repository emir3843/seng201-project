// projenin tek giris noktasi. her task'in test senaryosu ayri bir metotta,
// main hepsini sirayla calistiriyor ki tum ciktilar tek seferde gorulsun
public class Main {

    public static void main(String[] args) {
        runTask1();
        printSeparator();
        runTask2();
        printSeparator();
        runTask3();
        printSeparator();
        runTask4();
    }

    // task 1 test senaryosu: 5 ogrenci ekle, 1 tane sil, 1 tane ara, listeyi yazdir
    private static void runTask1() {
        System.out.println("=== TASK 1: STUDENT LIST (SINGLY LINKED LIST) ===");
        StudentList list = new StudentList();

        list.addStudent(new Student(101, "Ayse Yilmaz", "Computer Engineering", 3.65, 68));
        list.addStudent(new Student(102, "Mehmet Kaya", "Software Engineering", 3.12, 54));
        list.addStudent(new Student(103, "Elif Demir", "Computer Engineering", 3.88, 74));
        list.addStudent(new Student(104, "Can Ozturk", "Industrial Engineering", 2.75, 42));
        list.addStudent(new Student(105, "Zeynep Arslan", "Software Engineering", 3.40, 60));

        System.out.println("Initial list (5 students):");
        list.printList();

        int removeId = 103;
        boolean removed = list.removeStudent(removeId);
        System.out.println("\nRemove student ID " + removeId + ": " + (removed ? "SUCCESS" : "NOT FOUND"));

        int searchId = 105;
        Student found = list.findStudent(searchId);
        System.out.println("Search student ID " + searchId + ": " + (found != null ? found : "NOT FOUND"));

        System.out.println("\nFinal list:");
        list.printList();
    }

    // task 2 test senaryosu: 8 istek ekle, 3 tanesini cikar, kalanlari yazdir
    // zamanlari sabit verdim ki her calistirmada ayni cikti gelsin
    private static void runTask2() {
        System.out.println("=== TASK 2: COURSE REGISTRATION QUEUE (FIFO) ===");
        RegistrationQueue queue = new RegistrationQueue();

        queue.enqueue(new RegistrationRequest(101, "SENG201", 1001L));
        queue.enqueue(new RegistrationRequest(102, "MATH221", 1002L));
        queue.enqueue(new RegistrationRequest(103, "SENG211", 1003L));
        queue.enqueue(new RegistrationRequest(104, "PHYS102", 1004L));
        queue.enqueue(new RegistrationRequest(105, "SENG201", 1005L));
        queue.enqueue(new RegistrationRequest(106, "CENG204", 1006L));
        queue.enqueue(new RegistrationRequest(107, "SENG213", 1007L));
        queue.enqueue(new RegistrationRequest(108, "HIST101", 1008L));

        System.out.println("Initial queue (size=" + queue.size() + "):");
        queue.printQueue();

        System.out.println("\nProcessing (dequeue) 3 requests:");
        for (int i = 1; i <= 3; i++) {
            RegistrationRequest processed = queue.dequeue();
            System.out.println("  Dequeued #" + i + ": " + processed);
        }

        System.out.println("\nRemaining queue (size=" + queue.size() + "):");
        queue.printQueue();
    }

    // task 3 test senaryosu: 5 kayit push, 2 pop, kalan yigini yazdir
    private static void runTask3() {
        System.out.println("=== TASK 3: COURSE DROP STACK (LIFO) ===");
        DropStack stack = new DropStack();

        stack.push(new DropRecord(101, "HIST101", 2001L));
        stack.push(new DropRecord(102, "PHYS102", 2002L));
        stack.push(new DropRecord(103, "MATH221", 2003L));
        stack.push(new DropRecord(104, "SENG211", 2004L));
        stack.push(new DropRecord(105, "CENG204", 2005L));

        System.out.println("Initial stack (size=" + stack.size() + "):");
        stack.printStack();

        System.out.println("\nPeek top record: " + stack.peek());

        System.out.println("\nProcessing (pop) 2 records:");
        for (int i = 1; i <= 2; i++) {
            DropRecord popped = stack.pop();
            System.out.println("  Popped #" + i + ": " + popped);
        }

        System.out.println("\nRemaining stack (size=" + stack.size() + "):");
        stack.printStack();
    }

    // task 4 test senaryosu: 10 ogrenci, 5 istek, 2 drop ekle, 4 istegi isle,
    // sistemi yazdir, sonra gpa'ya gore sirala
    private static void runTask4() {
        System.out.println("=== TASK 4: INTEGRATED UNIVERSITY REGISTRATION SYSTEM ===");
        UniversitySystem system = new UniversitySystem();

        // 10 ogrenci
        system.addStudent(new Student(201, "Ahmet Yildiz", "Computer Engineering", 3.45, 72));
        system.addStudent(new Student(202, "Selin Aydin", "Software Engineering", 3.92, 85));
        system.addStudent(new Student(203, "Burak Celik", "Computer Engineering", 2.84, 48));
        system.addStudent(new Student(204, "Merve Sahin", "Industrial Engineering", 3.60, 66));
        system.addStudent(new Student(205, "Emre Koc", "Software Engineering", 2.55, 36));
        system.addStudent(new Student(206, "Deniz Aksoy", "Electrical Engineering", 3.78, 80));
        system.addStudent(new Student(207, "Ece Kurt", "Computer Engineering", 3.18, 57));
        system.addStudent(new Student(208, "Kaan Ozdemir", "Software Engineering", 3.60, 69));
        system.addStudent(new Student(209, "Irem Polat", "Industrial Engineering", 3.05, 51));
        system.addStudent(new Student(210, "Mert Dogan", "Electrical Engineering", 3.33, 63));

        // 5 kayit istegi
        system.addRegistrationRequest(new RegistrationRequest(201, "SENG201", 3001L));
        system.addRegistrationRequest(new RegistrationRequest(202, "SENG201", 3002L));
        system.addRegistrationRequest(new RegistrationRequest(205, "MATH221", 3003L));
        system.addRegistrationRequest(new RegistrationRequest(207, "SENG211", 3004L));
        system.addRegistrationRequest(new RegistrationRequest(210, "PHYS201", 3005L));

        // 2 ders birakma kaydi
        system.addDropRecord(new DropRecord(203, "HIST101", 3101L));
        system.addDropRecord(new DropRecord(209, "ECON102", 3102L));

        // 4 istegi sirayla isle
        System.out.println("Processing 4 registration requests (FIFO):");
        for (int i = 0; i < 4; i++) {
            system.processRegistrationRequest();
        }

        // son durumu yazdir
        System.out.println("\nFinal System State:");
        system.printSystemState();

        // gpa'ya gore sirala (merge sort)
        System.out.println();
        system.sortAndPrintStudentsByGpa();

        // ekstra: son birakilan dersi geri al
        System.out.println("\nExtra - Undo last drop:");
        system.undoLastDrop(3200L);
    }

    // task ciktilari birbirine karismasin diye araya cizgi koyuyorum
    private static void printSeparator() {
        System.out.println();
        System.out.println("============================================================");
        System.out.println();
    }
}
