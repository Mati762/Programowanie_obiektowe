package Zad_8;

public class Zadanie8 {

    public static void methodA(){
        try {
            methodB();
        } catch (DataProcessingException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void methodB(){
        methodC();
    }

    public static void methodC(){
        throw new DataProcessingException("Błąd w C");
    }

    static void main(String[] args) {
        methodA();
    }
}
