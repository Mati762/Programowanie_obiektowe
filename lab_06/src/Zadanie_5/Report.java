package Zadanie_5;

public class Report implements Printable, Exportable, Savable{

    @Override
    public void print(){
        System.out.println("Drukowanie raportu");
    }

    @Override
    public void export(){
        System.out.println("Eksportowanie raportu");
    }

    @Override
    public void save(){
        System.out.println("Zapisywanie raportu");
    }
}
