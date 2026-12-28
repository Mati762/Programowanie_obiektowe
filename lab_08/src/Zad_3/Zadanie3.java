package Zad_3;

public class Zadanie3 {

    public static void checkAge(int age){
        if(age < 18){
            throw new IllegalArgumentException("Uzytkownik jest niepełnoletni");
        }
        System.out.println("Wiek: " + age);
    }

    public static void main(String[] args) {
        try {
            checkAge(5);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}
