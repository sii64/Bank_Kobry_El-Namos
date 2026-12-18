public class Transaction {
    private final int transactionNo;
    private final int accountNo;
    private final String type; // "Deposit" or "Withdraw"
    private final int amount;
    private String status; // "Completed" or "Reversed"

    public Transaction(int transactionNo, int accountNo, String type, int amount) {
        this.transactionNo = transactionNo;
        this.accountNo = accountNo;
        this.type = type;
        this.amount = amount;
        this.status = "Completed";
    }

    public int getAccountNo()     {return accountNo;}
    public int getAmount()        {return amount;}
    public int getTransactionNo() {return transactionNo;}
    public String getStatus()     {return status;}
    public String getType()       {return type;}

    public boolean isReversed()   { return status.equals("Reversed"); }
    public void markReversed()    { status = "Reversed"; }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionNo=" + transactionNo +
                ", accountNo=" + accountNo +
                ", type='" + type + '\'' +
                ", amount=" + amount +
                ", status='" + status + '\'' +
                '}';
    }
}

