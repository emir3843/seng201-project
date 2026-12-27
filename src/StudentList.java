// ogrencileri tutan tek yonlu bagli liste (java'nin LinkedList'ini kullanmadan)
public class StudentList {

    // her dugum bir ogrenci ve sonraki dugumun adresini tutuyor
    private static class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head; // listenin basi
    private Node tail; // listenin sonu, sona eklerken tum listeyi gezmemek icin tutuyorum
    private int size;

    public StudentList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    // ogrenciyi listenin sonuna ekler. tail oldugu icin O(1)
    public void addStudent(Student s) {
        if (s == null) {
            return;
        }
        Node newNode = new Node(s);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    // id'si verilen ogrenciyi siler, bulamazsa false doner
    public boolean removeStudent(int id) {
        if (head == null) {
            return false;
        }

        // silinecek ogrenci en bastaysa head'i bir sonrakine kaydiriyorum
        if (head.data.getStudentId() == id) {
            head = head.next;
            // liste tamamen bosaldiysa tail de null olmali
            if (head == null) {
                tail = null;
            }
            size--;
            return true;
        }

        // ortada veya sondaysa: silinecek dugumun bir oncesinde durmam lazim, geri gidemiyorum
        Node current = head;
        while (current.next != null) {
            if (current.next.data.getStudentId() == id) {
                // son eleman siliniyorsa tail'i guncellemezsem sonraki ekleme bozulur
                if (current.next == tail) {
                    tail = current;
                }
                current.next = current.next.next;
                size--;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // bastan sona tek tek bakarak ogrenciyi arar, yoksa null doner
    public Student findStudent(int id) {
        Node current = head;
        while (current != null) {
            if (current.data.getStudentId() == id) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    public int getSize() {
        return size;
    }

    // listedeki tum ogrencileri numarali yazdirir
    public void printList() {
        if (head == null) {
            System.out.println("  (Student list is empty)");
            return;
        }
        Node current = head;
        int index = 1;
        while (current != null) {
            System.out.println("  " + index + ". " + current.data);
            current = current.next;
            index++;
        }
    }

    // task 4'teki siralama icin listeyi diziye ceviriyor, merge sort dizide daha kolay
    public Student[] toArray() {
        Student[] array = new Student[size];
        Node current = head;
        int i = 0;
        while (current != null) {
            array[i] = current.data;
            current = current.next;
            i++;
        }
        return array;
    }
}
