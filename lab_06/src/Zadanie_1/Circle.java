package Zadanie_1;

public class Circle extends Shape{
    private double r;

    public Circle(double r) {
        super("Circle");
        this.r = r;
    }

    @Override
    public double area(){
        return 3.14 * (r * r);
    }
}
