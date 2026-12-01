package Zadanie_2;

public class Main22 {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Jan Kowalski", 1000.0);

        BankAccount.Transaction transaction = account.new Transaction("Konto", 500.0);

        transaction.print();
    }
}
