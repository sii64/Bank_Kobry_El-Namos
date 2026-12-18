public class Account {

    //Node class data
    private final int  accountNo;
    private String holderName;
    private int balance;
    private Account next;

    //Constructor to initialize Data fields
    public Account(int accountNo, String holderName) {
        this.accountNo = accountNo;
        this.holderName = holderName;
        balance = 0;
        this.next = null;
    }

    public int getAccountNo()        {return accountNo;}
    public String getHolderName()    {return holderName;}
    public int getBalance()          {return balance;}
    public Account getNext()         {return next;}

    public void setNext(Account next) {this.next = next;}


    public boolean deposit(int amount)
    {
        if(amount <= 0) return false;
        this.balance += amount;
        return true;

    }
    public boolean withdraw(int amount)
    {
        if(amount <= 0 || amount > balance) return false;
        this.balance -= amount;
        return true;
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountNo=" + accountNo +
                ", holderName='" + holderName + '\'' +
                ", balance=" + balance +
                '}';
    }
}
