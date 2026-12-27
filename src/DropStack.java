// birakilan dersleri tutan yigin. son giren ilk cikar (LIFO), geri alma icin uygun
public class DropStack {

    private static class Node {
        DropRecord data;
        Node next;

        Node(DropRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top; // yiginda her islem ustte oldugu icin sadece top yeterli
    private int count;

    public DropStack() {
        this.top = null;
        this.count = 0;
    }

    // yeni kaydi en uste koyar, yeni dugumun next'i eski top oluyor
    public void push(DropRecord record) {
        if (record == null) {
            return;
        }
        Node newNode = new Node(record);
        newNode.next = top;
        top = newNode;
        count++;
    }

    // en ustteki kaydi cikarip dondurur, bossa null
    public DropRecord pop() {
        if (top == null) {
            return null;
        }
        DropRecord removed = top.data;
        top = top.next;
        count--;
        return removed;
    }

    // en ustteki kayda bakar ama silmez (pop'tan farki bu)
    public DropRecord peek() {
        if (top == null) {
            return null;
        }
        return top.data;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public int size() {
        return count;
    }

    // ustten alta dogru yazdirir, en usttekine [TOP] yaziyorum
    public void printStack() {
        if (top == null) {
            System.out.println("  (Drop stack is empty)");
            return;
        }
        Node current = top;
        int position = 1;
        while (current != null) {
            String label = (position == 1) ? " [TOP]" : "";
            System.out.println("  " + position + ". " + current.data + label);
            current = current.next;
            position++;
        }
    }
}
