// projenin tek giris noktasi. her task'in test senaryosu ayri bir metotta,
// main hepsini sirayla calistiriyor ki tum ciktilar tek seferde gorulsun
public class Main {

    public static void main(String[] args) {
        runTask1();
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
}
