package Zadanie_13;

public class Main {
    public static void printShape(Shape shape) {
        System.out.println("Figura: " + shape.getName() + ", Pole: " + shape.area());
    }

    public static void main(String[] args) {
        Shape[] shapes = {
                new Circle(5),
                new Rectangle(4, 6),
                new Triangle(3, 8)
        };

        for (Shape shape : shapes) {
            printShape(shape);
        }
    }
}