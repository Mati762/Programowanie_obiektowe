package Zad_1;
import java.util.Scanner;

public class Zadanie {
    public static void main(String[] args) {
        try (
                Scanner scanner = new Scanner(System.in);
        ) {
            System.out.print("Podaj liczbę: ");
            String tekst = scanner.nextLine();
            int liczba = Integer.parseInt(tekst);
            System.out.println(liczba);
        } catch (NumberFormatException e) {
            System.out.println("To nie liczba: " + e.getMessage());
        }
    }
}
