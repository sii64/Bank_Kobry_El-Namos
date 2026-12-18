public class BankController
{
    private final AccountList accounts= new AccountList();
    private final TellerLine line = new TellerLine();
    private final TransactionLog log = new TransactionLog();
    private final UndoStack undoStack = new UndoStack();
    //Screen 3
    private boolean isValidName(String name) {
        for (int i = 0; i < name.length(); i++) {
            char c = name.charAt(i);
            if (!Character.isLetter(c) && c != ' ') {
                return false;
            }
        }
        return true;
    }
    // return -1  means -> name is invalid
    public int openAccount(String holderName) {
        if (holderName == null) return -1;

        String cleanName = holderName.trim().replaceAll("\\s+", " ");
        if (cleanName.isEmpty() || !isValidName(cleanName)) return -1;

        Account newAcc = accounts.openAccount(cleanName);
        return newAcc.getAccountNo();
    }

    //Screen 4
    public String closeAccount(int accountNo){
        Account acc = accounts.findAccount(accountNo);
        if(acc == null)                     return "Account Not found";
        if(acc.getBalance() != 0)           return "Balance Is not Zero";
        if(line.contains(accountNo))        return "Customer Is waiting in the line";
        if(undoStack.contains(accountNo))   return "Account has a transaction that can be undone";

        accounts.removeAccount(accountNo);
        return "Account closed Successfully";

    }

    //Screen 5
    public void displayAccounts(){
        accounts.display();
    }

    // Screen 6
    public String serveNextCustomer(){
        Request next = line.peek();
        if(next == null)                return "No customers waiting";
        if(undoStack.isFull())       return "Undo history Is full";
        if(log.isFull())             return "Transaction log Is full";

        line.dequeue();
        String currentServed = "Serving: " + next + "\n";
        Account acc = accounts.findAccount(next.getAccountNo());
        if(acc == null)              return "Account not found"; // can not be happened

        boolean done;
        if(next.getType() == Request.DEPOSIT)
        {
            done = acc.deposit(next.getAmount());
        } else {
            done = acc.withdraw(next.getAmount());
        }
        if(!done) return currentServed + "Insufficient balance";
        int txnNo = log.addTransaction(next.getAccountNo(), next.getTypeName(), next.getAmount());
        Transaction t = log.findByTransactionNo(txnNo);
        undoStack.push(t);

        return currentServed
                + "----- Receipt -----\n"
                + "Transaction No: " + txnNo + "\n"
                + "Account: " + next.getAccountNo() + "\n"
                + "Type: " + next.getTypeName() + "\n"
                + "Amount: " + next.getAmount() + "\n"
                + "New balance: " + acc.getBalance();

    }
    //Screen 7
    public String undoLastTransaction(){
        Transaction t = undoStack.peek();
        if(t == null) return "Nothing To undo";

        Account acc = accounts.findAccount(t.getAccountNo());
        if(acc == null) return "Account Not found";

        if(t.getType().equalsIgnoreCase("deposit")){
            acc.withdraw(t.getAmount());
        } else {
            acc.deposit(t.getAmount());
        }

        undoStack.pop();
        t.markReversed();

        return "Undone: " + t.getType() + " " + t.getAmount()
                + " (Transaction " + t.getTransactionNo() + ")\n"
                + "New balance: " + acc.getBalance();
    }
    //Screen 8
    public String showDashboard()
    {
        Request frontAcc = line.peek();
        Transaction topAcc = undoStack.top();
        return "========== Dashboard ==========\n"
                + "Accounts: " + accounts.count() + "\n"
                + "Total money in bank: " + accounts.getTotalMoney() + "\n"
                + "Customers waiting: " + line.count()
                + (frontAcc == null ? "" : " (front account: " + frontAcc.getAccountNo() + ")") + "\n"
                + "Undo history size: " + undoStack.count()
                + (topAcc == null ? "" : " (top transaction: " + topAcc.getTransactionNo() + ")") + "\n"
                + "Transactions: " + log.count() + "\n"
                + "Reversed transactions: " + log.reversedCount();

    }

    //Screen 10
    public String joinLine(int accNo, int txnType, int amount){
        Request r = new Request(accNo,txnType,amount);
        Account acc = accounts.findAccount(accNo);

        if(acc == null)                                                  return "Account Not found";
        if(txnType != Request.DEPOSIT && txnType != Request.WITHDRAW)    return "Invalid request";
        if(amount <= 0)                                                  return "Amount Must be Positive";
        int position = line.enqueue(r);
        return (position == -1) ? "Sorry, Line is Full" :  "Your number is: " + position+ " in the line";

    }


    //Screen 11
    public String checkBalance(int accNo)
    {
        Account acc = accounts.findAccount(accNo);
        if(acc == null) return "Account not found";

        return "Holder Name :"+ acc.getHolderName() + '\n'
                + "Balance :" +acc.getBalance();
    }

    //Screen 12
    //if input == 1 then Search by Account number
    //if input == 2 then Search by Txn number
    public void findTransaction(int typeOfSearch, int key){
        if(typeOfSearch != 1 && typeOfSearch != 2){
            System.out.println("Invalid input in type of search Filed");
        } else {
            if(typeOfSearch == 1){
                log.searchByAccount(key);
            } else {
                log.searchByTransactionNo(key);
            }
        }

    }



}




