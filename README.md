# Bank Branch System

A console application that simulates a bank branch: an admin manages customer accounts and serves the customers waiting at the teller window, and customers can join the line, check their balance and search for transactions.

**Course:** Data Structures | **Faculty:** Alexandria National University | **Language:** Java

> All data structures are built from scratch. No built-in lists, stacks, queues or linked list classes are used.

---

## Team

| # | Name | Module |
|---|------|--------|
| 1 | _Name_ | Account List (Singly Linked List) |
| 2 | _Name_ | Teller Line (Circular Queue) |
| 3 | _Name_ | Undo History (Stack) |
| 4 | _Name_ | Transaction Log (Array & Searching) |
| 5 | _Name_ | Bank Controller & Integration |
| 6 | _Name_ | UI Menus, Validation & Report |

---

## Features

**Admin**
- Open and close accounts
- View all accounts
- Serve the next customer in the line
- Undo the last transaction
- View the dashboard

**Customer**
- Join the teller line (deposit or withdraw)
- Check account balance
- Find a transaction by account number or by transaction number

---

## Data Structures

| Module | Data structure | Capacity | Purpose |
|--------|----------------|----------|---------|
| `AccountList` | Singly linked list | Unlimited | Stores customer accounts |
| `TellerLine` | Circular queue (array) | 3 | Customers waiting to be served |
| `UndoStack` | Stack (array) | 20 | Transactions that can still be undone |
| `TransactionLog` | Array | 100 | Permanent record of every successful transaction |

### How the modules work together

```
Customer joins the line  ->  TellerLine (enqueue)
                                  |
                         Serve next customer
                                  |
        AccountList (find account, deposit / withdraw)
                                  |
        TransactionLog (record, gets a transaction number)
                                  |
              UndoStack (push the transaction)
                                  |
                          Receipt is printed
```

- **TransactionLog** is the permanent history. An undone transaction stays in the log with the status `Reversed`.
- **UndoStack** only holds transactions that can still be undone (LIFO). A transaction is removed from it when it is undone.
- **BankController** connects the four modules and contains no data structure logic itself.

---

## Bank Rules

- Account numbers start at **5001** and are never reused.
- Transaction numbers start at **1001**. A number is given only when a request succeeds.
- Amounts are positive whole numbers, and a balance can never become negative.
- An account can be closed only if its balance is 0, it is not waiting in the line, and it has no transaction in the undo stack.
- The transaction log is always sorted by transaction number, which is why binary search works on it.

---

## Project Structure

```
src/
 ├─ Main.java              Entry point
 ├─ Account.java           Node of the linked list
 ├─ AccountList.java       Singly linked list of accounts
 ├─ Request.java           A customer request waiting in the line
 ├─ TellerLine.java        Circular queue
 ├─ Transaction.java       One record in the log
 ├─ TransactionLog.java    Array, linear search and binary search
 ├─ UndoStack.java         Stack
 └─ BankController.java    Connects all modules
```

---

## Complexity (Big-O)

| Module | Operation | Time |
|--------|-----------|------|
| `AccountList` | `openAccount` | O(n) |
| `AccountList` | `findAccount` | O(n) |
| `AccountList` | `removeAccount` | O(n) |
| `TellerLine` | `enqueue` | O(1) |
| `TellerLine` | `dequeue` | O(1) |
| `TellerLine` | `contains` | O(n) |
| `UndoStack` | `push` | O(1) |
| `UndoStack` | `pop` | O(1) |
| `UndoStack` | `contains` | O(n) |
| `TransactionLog` | `addTransaction` | O(1) |
| `TransactionLog` | Binary search by transaction number | O(log n) |
| `TransactionLog` | Linear search by account number | O(n) |

---

## How to Run

**Requirements:** JDK 11 or newer.

**From IntelliJ IDEA**
1. Open the project folder.
2. Open `Main.java` and press **Run**.

**From the terminal**
```bash
javac -d out src/*.java
java -cp out Main
```

---

## Notes

- Every input is validated, and the program does not crash on wrong input.
- Teller line capacity, undo stack capacity and transaction log capacity are kept as constants so they are easy to change.
