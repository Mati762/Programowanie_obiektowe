package Zadanie_11;

public class Main11 {
    public static void main(String[] args) {
        Engine engine = new Engine();
        Gearbox gearbox = new Gearbox();

        Car car = new Car(engine, gearbox);
        car.start();
    }
}