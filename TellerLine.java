
public class TellerLine {

    public static final int CAPACITY = 3;

    private final Request[] items = new Request[CAPACITY];
    private int front = 0;
    private int size = 0;

    public int count()       { return size; }
    public boolean isEmpty() { return size == 0; }
    public boolean isFull()  { return size == CAPACITY; }

    public int enqueue(Request request) {
        if (isFull()) return -1;
        int rear = (front + size) % CAPACITY;
        items[rear] = request;
        size++;
        return size; // return the position in the line
    }

    public Request dequeue() {
        if (isEmpty()) return null;
        Request first = items[front];
        items[front] = null;
        front = (front + 1) % CAPACITY;
        size--;
        return first;
    }

    public Request peek() {
        if (isEmpty()) return null;
        return items[front];
    }

    public boolean contains(int accountNo) {
        for (int i = 0; i < size; i++) {
            int index = (front + i) % CAPACITY;
            if (items[index].getAccountNo() == accountNo) return true;
        }
        return false;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("No customers waiting.");
            return;
        }
        for (int i = 0; i < size; i++) {
            int index = (front + i) % CAPACITY;
            System.out.println((i + 1) + ". " + items[index]);
        }
    }
}