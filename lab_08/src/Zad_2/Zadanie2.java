package Zad_2;

public class Zadanie2 {
    public static int divide(int a, int b){
        return a / b;
    }

    public static void main(String[] args) {
        try{
            System.out.println(divide(4, 0));
        }
        catch (ArithmeticException a){
            System.out.println("Nie mozna dzielic przez 0: " + a.getMessage());
        }
    }
}
// Czy dla tej metody lepsze byłoby wcześniejsze sprawdzenie b == 0, czy łapanie ArithmeticException?
// Lepsze byłoby sprawdzenie b == 0, bez sensu łapac błąd jak mozna w metodzie zabezpieczyc sie przed niechcianą wartościa
