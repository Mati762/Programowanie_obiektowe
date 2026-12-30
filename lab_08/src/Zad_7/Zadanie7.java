package Zad_7;

public class Zadanie7 {

    public static int pobierzCyfre(String word, int index){
        char x = word.charAt(index); //
        String a = String.valueOf(x);
        return Integer.parseInt(a);
    }


    static void main(String[] args) {
        try {
            pobierzCyfre("beka", 10);
        }catch (NumberFormatException | IndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }
    }
}
