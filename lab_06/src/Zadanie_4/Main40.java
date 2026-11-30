package Zadanie_4;

public class Main40 {
    public static void main(String[] args){
        Printable[] elements = {
                new Invoice(),
                new Report(),
                new Ticket()
        };

        for (Printable element : elements){
            element.print();
        }
    }

}
