package Zadanie_13;

public class Rectangle extends Shape{
    private double a;
    private double b;

    public Rectangle(double a, double b){
        this.a = a;
        this.b = b;
    }

    @Override
    public double area(){
        return a * b;
    }

    @Override
    public String getName(){
        return "Rectangle";
    }
}
