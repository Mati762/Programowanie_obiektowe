package Zadanie_9;

public class Penguin extends Bird{
    public Penguin(){
        super("Pingwin");
    }

    public void swim(){
        System.out.println(getName() + " swietnie plywa w wodzie.");
    }
}
