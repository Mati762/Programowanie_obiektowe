package Zad_4;

public class Zadanie4 {

    public static void validateEmail(String email)
            throws InvalidEmailException {
        if (email == null || !email.contains("@") || email.indexOf('.', email.indexOf('@')) == -1) {
            throw new InvalidEmailException("Niepoprawny adres e-mail.");
        }
    }


    static void main(String[] args) {
        try {
            validateEmail("abc.pl");
        }catch (InvalidEmailException e){
            System.out.println(e.getMessage());
        }
    }
}