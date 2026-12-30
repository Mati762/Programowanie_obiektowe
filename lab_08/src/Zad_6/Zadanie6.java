package Zad_6;

public class Zadanie6 {
    public static void main(String[] args) {
        try {
            int dzielenie = 10 / 0;
        } catch (NumberFormatException e) {
            System.out.println("Złapano NumberFormatException: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Złapano RuntimeException: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Złapano Exception: " + e.getMessage());
        }
    }
}
