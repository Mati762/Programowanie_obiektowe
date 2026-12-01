package Zadanie_11;

public class Car {
    private Engine engine;
    private Gearbox gearbox;

    public Car(Engine engine, Gearbox gearbox) {
        this.engine = engine;
        this.gearbox = gearbox;
    }

    public void start() {
        engine.start();
        gearbox.changeGear(1);
        System.out.println("Samochod jest gotowy do jazdy.");
    }
}