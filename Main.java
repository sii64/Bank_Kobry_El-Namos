public class Main {
    public static void main(String[] args) {
        BankController bank = new BankController();

        bank.openAccount("Mohamed Abo Trika");
        System.out.println(bank.joinLine(5001, 1, 500));
        System.out.println(bank.joinLine(9999, 1, 100));
        System.out.println(bank.serveNextCustomer());
        System.out.println(bank.checkBalance(5001));

        bank.findTransaction(1, 5001);
        bank.findTransaction(2, 1001);
        bank.findTransaction(2, 7777);

    }
}