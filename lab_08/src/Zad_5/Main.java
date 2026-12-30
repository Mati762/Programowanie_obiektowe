package Zad_5;

public class Main {
    static void main(String[] args) {
        BankAccount konto1 = new BankAccount(500);

        try{
            konto1.withdraw(0);
        }catch (InsufficientFundsException | IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}
