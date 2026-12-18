public class AccountList {

    private Account head = null;
    private int count = 0;
    private int nextAccountNo = 5001;

    public int count() {
        return count;
    }

    public Account openAccount(String holderName) {
        Account newAccount = new Account(nextAccountNo++ , holderName);
        if (head == null) {
            head = newAccount;
        } else {
            Account temp = head;
            while (temp.getNext() != null) {
                temp= temp.getNext();
            }
            temp.setNext(newAccount);
        }
        count++;
        return newAccount;
    }

    public Account findAccount(int accountNo) {
        Account temp = head;
        while (temp != null) {
            if (temp.getAccountNo() == accountNo) {
                return temp;
            }
            temp = temp.getNext();
        }
        return null;
    }

    public boolean removeAccount(int accountNo) {
        if (head == null) return false;
        if (head.getAccountNo() == accountNo) {
            head = head.getNext();
            count--;
            return true;
        }

        Account previous = head;
        Account current = head.getNext();
        while (current != null) {
            if (current.getAccountNo() == accountNo) {
                previous.setNext(current.getNext());
                count--;
                return true;
            }

            previous = current;
            current = current.getNext();

        }
        return false;
    }

    public int getTotalMoney() {
        int total = 0;
        Account temp = head;
        while (temp != null) {
            total += temp.getBalance();
            temp = temp.getNext();
        }
        return total;
    }
    public void display()
    {
        if(head == null) {
            System.out.println("No Accounts to display");
            return;
        }
        Account temp = head;
        while (temp != null){
            System.out.println(temp);
            temp = temp.getNext();
        }
    }
}
