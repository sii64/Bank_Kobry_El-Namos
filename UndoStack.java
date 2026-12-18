public class UndoStack {
    // Maximum number of transactions in the stack
    private static final int CAPACITY = 20;
    // Index of the top element
    private int top = -1;
    // Array used to store transactions
    private final Transaction[] stack = new Transaction[CAPACITY];

    // Checks if the stack is empty
    public boolean isEmpty() {
        return top == -1;
    }

    // Checks if the stack is full
    public boolean isFull() {
        return top == CAPACITY - 1;
    }

    // Adds a transaction to the top of the stack
    public boolean push(Transaction transaction) {
        if (transaction == null || isFull()) {
            return false;
        }
        top++;
        stack[top] = transaction;
        return true;
    }

    // Removes and returns the top transaction
    public Transaction pop() {
        if (isEmpty()) {
            return null;
        }
        Transaction transaction = stack[top];
        stack[top] = null; // Clear the slot so the old record is not kept
        top--;
        return transaction;
    }


    // Returns the top transaction without removing it
    public Transaction top() {
        if (isEmpty()) {
            return null;
        }
        return stack[top];
    }


    // Returns the top transaction using top()
    public Transaction peek() {
        return top();
    }

    // Returns the number of transactions in the stack
    public int count() {
        return top + 1;
    }

    // Displays transactions from newest to oldest
    public void display() {
        if (isEmpty()) {
            System.out.println("Undo History is Empty.");
            return;
        }
        System.out.println("Undo History: " + count() + "/" + CAPACITY);
        for (int i = top; i > -1; i--) {
            System.out.println(stack[i]);
        }
    }

    // Checks whether an account has a transaction in the undo stack
    public boolean contains(int accountNo) {// Only the used part, not all 20
        for (int i = 0; i <= top; i++) {
            if (stack[i] != null && accountNo == stack[i].getAccountNo()) {
                return true;
            }
        }

        return false;
    }
}