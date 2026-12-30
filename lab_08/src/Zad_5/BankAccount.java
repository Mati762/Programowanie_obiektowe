package Zad_5;

public class BankAccount {
    double balance;

    public BankAccount(double balance){
        this.balance = balance;
    }

    public void withdraw(double amount)
        throws InsufficientFundsException{
        if (amount <= 0){
            throw new IllegalArgumentException("Błąd!");
        } else if(amount > balance){
            throw new InsufficientFundsException("Brak środkow na koncie!");

        }else {
            balance -= amount;
        }
    }
}
