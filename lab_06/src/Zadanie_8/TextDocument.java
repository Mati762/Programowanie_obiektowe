package Zadanie_8;

public class TextDocument implements ReadWrite{

    @Override
    public void read(){
        System.out.println("Odczytywanie dokummentu tekstowego");
    }

    @Override
    public void write(){
        System.out.println("Zapisywanie dokumentu tekstowego");
    }
}
