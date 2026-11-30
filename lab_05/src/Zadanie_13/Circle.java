package Zadanie_13;

public class Circle extends Shape{
    private double r;

    public Circle(double r) {
        this.r = r;
    }

    @Override
    public double area(){
        return 3.14 * (r * r);
    }

    @Override
    public String getName(){
        return "Circle";
    }
}
