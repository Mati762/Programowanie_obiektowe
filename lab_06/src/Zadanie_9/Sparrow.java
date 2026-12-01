package Zadanie_9;

public class Sparrow extends Bird implements Flyable{
    public Sparrow(){
        super("Wrobel");
    }

    @Override
    public void fly(){
        System.out.println(getName() + " lata nisko miedzy drzewami.");
    }
}
