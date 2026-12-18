public class TransactionLog {

    public static final int CAPACITY = 100;

    private final Transaction[] log = new Transaction[CAPACITY];
    private int size = 0;
    private int nextTransactionNo = 1001;

    public boolean isEmpty() { return size == 0; }
    public boolean isFull()  { return size == CAPACITY; }
    public int count()       { return size; }

    public int reversedCount() {
        int count = 0;
        for (int i = 0; i < size; i++) {
            if (log[i].isReversed()) count++;
        }
        return count;
    }

    public int addTransaction(int accountNo, String type, int amount) {
        if (isFull()) return -1;
        Transaction t = new Transaction(nextTransactionNo, accountNo, type, amount);
        log[size++] = t;
        nextTransactionNo++;
        return t.getTransactionNo();
    }

    public Transaction findByTransactionNo(int transactionNo) {
        int left = 0, right = size - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            int midNo = log[mid].getTransactionNo();
            if (midNo == transactionNo) return log[mid];
            else if (midNo < transactionNo) left = mid + 1;
            else right = mid - 1;
        }
        return null;
    }

    public boolean markReversed(int transactionNo) {
        Transaction t = findByTransactionNo(transactionNo);
        if (t == null) return false;
        t.markReversed();
        return true;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Transaction log is empty!");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.println(log[i]);
        }
    }

    public void searchByAccount(int accountNo) {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (log[i].getAccountNo() == accountNo) {
                System.out.println(log[i]);
                found = true;
            }
        }
        if (!found) System.out.println("Not found");
    }

    // Binary search by transaction number, with comparisons counter
    public void searchByTransactionNo(int key) {
        int left = 0, right = size - 1, comparisons = 0;
        while (left <= right) {
            int mid = (left + right) / 2;
            comparisons++;
            int midNo = log[mid].getTransactionNo();
            if (midNo == key) {
                System.out.println(log[mid]);
                System.out.println("Comparisons: " + comparisons);
                return;
            } else if (midNo < key) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        System.out.println("Not found");
        System.out.println("Comparisons: " + comparisons);
    }
}