package Zadanie_1;

public class Rectangle extends Shape {
    private double a;
    private double b;

    public Rectangle(double a, double b) {
        super("Prostokat");
        this.a = a;
        this.b = b;
    }

    @Override
    public double area(){
        return a * b;
    }

}
