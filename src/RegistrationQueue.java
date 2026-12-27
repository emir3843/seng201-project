// kayit isteklerini tutan kuyruk. ilk gelen ilk islenir (FIFO), kayitta adil olmasi icin
public class RegistrationQueue {

    private static class Node {
        RegistrationRequest data;
        Node next;

        Node(RegistrationRequest data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front; // cikarma buradan (en eski istek)
    private Node rear;  // ekleme buraya (en yeni istek)
    private int count;

    public RegistrationQueue() {
        this.front = null;
        this.rear = null;
        this.count = 0;
    }

    // yeni istegi kuyrugun sonuna ekler, O(1)
    public void enqueue(RegistrationRequest request) {
        if (request == null) {
            return;
        }
        Node newNode = new Node(request);
        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        count++;
    }

    // en bastaki istegi cikarip dondurur, bossa null
    public RegistrationRequest dequeue() {
        if (front == null) {
            return null;
        }
        RegistrationRequest removed = front.data;
        front = front.next;
        // kuyruk bosaldiysa rear'i da null yapmazsam silinmis dugumu gostermeye devam eder
        if (front == null) {
            rear = null;
        }
        count--;
        return removed;
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    // bekleyen istekleri bastan sona yazdirir
    public void printQueue() {
        if (front == null) {
            System.out.println("  (Registration queue is empty)");
            return;
        }
        Node current = front;
        int position = 1;
        while (current != null) {
            System.out.println("  " + position + ". " + current.data);
            current = current.next;
            position++;
        }
    }
}
