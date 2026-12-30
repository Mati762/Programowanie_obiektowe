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

// IllegalArgumentException (unchecked) użyto do dla błędnych danych wejściowych
// InsufficientFundsException (checked) użyto jako wyjątku domenowego dla normalnego, ale przewidywalnego przypadku